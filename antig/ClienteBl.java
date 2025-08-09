package com.example.optos.bl;

import java.sql.Date;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.optos.dto.RequestCDto;
import com.example.optos.dto.ResponseCDto;
import com.example.optos.dto.ResponseCcDto;
import com.example.optos.dto.ResponseCclDto;
import com.example.optos.dto.ResponseDto;
import com.example.optos.entity.ClienteDao;
import com.example.optos.entity.repository.ClienteRepository;
@Service
public class ClienteBl {
    @Autowired
    private ClienteRepository clienteRepository;

    public ResponseCcDto crearCliente(RequestCDto request){
        ClienteDao clienteV = clienteRepository.verficarDuplicado(request.getCi(),request.getExtension());
        if(clienteV == null){
            try {
                ClienteDao cliente = new ClienteDao();
                cliente.setNombre(request.getNombre());
                cliente.setApellidoM(request.getApellidoM());
                cliente.setApellidoP(request.getApellidoP());
                cliente.setCi(request.getCi());
                cliente.setExtension(request.getExtension());
                cliente.setComplemento(request.getComplemento());
                cliente.setDireccionDomicilio(request.getDireccionDomicilio());
                cliente.setDireccionTrabajo(request.getDireccionTrabajo());
                cliente.setTelefono(request.getTelefono());
                cliente.setTelefonoReferencia(request.getTelefonoReferencia());
                cliente.setFechaNacimiento(request.getFechaNacimiento());
                cliente.setOcupacion(request.getOcupacion());
                cliente.setGenero(request.getGenero());                
                clienteRepository.save(cliente);
                return new ResponseCcDto(true, "cliente creado de manera correcta",null,null);
            } catch (Exception e) {
                e.printStackTrace();
                return new ResponseCcDto(false,"No se ha logrado crear al cliente",null,null);
            }
        }else{
            Long idCliente = clienteV.getIdCliente();
            Boolean activo = clienteV.getStatus();
            String msg = "";
            if (activo) {
                msg = "El numero de carnet "+request.getCi()+" "+request.getExtension()+" "+request.getComplemento()+" ya esta registrado, esta activo";
            }else{
                msg = "El numero de carnet "+request.getCi()+" "+request.getExtension()+" "+request.getComplemento()+" ya esta registrado, esta inactivo";
            }
            return new ResponseCcDto(false,msg,idCliente,activo);
        }
    }

    public List<ResponseCDto> ListarClientes() {
        try {
            List<ClienteDao> clienteD = clienteRepository.allClientes();
            List<ResponseCDto> responseCDto = clienteD.stream().map(cliente -> new ResponseCDto(cliente.getIdCliente(),cliente.getNombre(),cliente.getApellidoP(),cliente.getApellidoM(),cliente.getCi(),cliente.getExtension(),cliente.getComplemento(),obtenerEdad(cliente.getFechaNacimiento()),cliente.getFechaNacimiento(), cliente.getGenero(),cliente.getTelefono(),cliente.getTelefonoReferencia(),cliente.getDireccionDomicilio(),cliente.getDireccionTrabajo(),cliente.getOcupacion())).toList();
            return responseCDto;          
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ResponseDto actualizarCliente(RequestCDto request, Long idCliente){
        ClienteDao cliente = clienteRepository.find(idCliente);
        if(cliente != null){
            try {
                cliente.setNombre(request.getNombre());
                cliente.setApellidoP(request.getApellidoP());
                cliente.setApellidoM(request.getApellidoM());
                cliente.setCi(request.getCi());
                cliente.setExtension(request.getExtension());
                cliente.setComplemento(request.getComplemento());
                cliente.setFechaNacimiento(request.getFechaNacimiento());
                cliente.setGenero(request.getGenero());
                cliente.setTelefono(request.getTelefono());
                cliente.setTelefonoReferencia(request.getTelefonoReferencia());
                cliente.setDireccionDomicilio(request.getDireccionDomicilio());
                cliente.setDireccionTrabajo(request.getDireccionTrabajo());
                cliente.setOcupacion(request.getOcupacion());
                clienteRepository.save(cliente);
                return new ResponseDto(true, "Cliente actualizado de manera correcta");
            } catch (Exception e) {
                e.printStackTrace();
                return new ResponseDto(false,"No se ha logrado actualizar al cliente");
            }
        }else{
            return new ResponseDto(false,"El cliente no se encuentra registrado");
        }
    }

    public ResponseDto eliminarCliente(Long idCliente){
        ClienteDao cliente = clienteRepository.find(idCliente);
        if(cliente != null){
            try {
                cliente.setStatus(false);
                clienteRepository.save(cliente);
                return new ResponseDto(true, "Cliente eliminado de manera correcta");
            } catch (Exception e) {
                e.printStackTrace();
                return new ResponseDto(false,"No se ha logrado eliminar al cliente");
            }
        }else{
            return new ResponseDto(false,"El cliente no se encuentra registrado");
        }
    }


    private int obtenerEdad(Date fechaNacimiento){
        LocalDate nacimiento = fechaNacimiento.toLocalDate();
        Period anio = Period.between(nacimiento, LocalDate.now());
        int edad = anio.getYears();
        return edad;
    }

    public ResponseDto ActivarCliente(Long idCliente){
        try {
            ClienteDao cliente = clienteRepository.getReferenceById(idCliente);
            cliente.setStatus(true);
            clienteRepository.save(cliente);
            return new ResponseDto(true,"se ha activado al cliente de manera correcta.");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseDto(false,"Error al activar el cliente.");
        }
    }

    public ResponseCclDto obtenerDatosCliente(Long idCliente){
        try {
            ClienteDao cliente = clienteRepository.getReferenceById(idCliente);
            return new ResponseCclDto(cliente.getNombre(),cliente.getApellidoP(),cliente.getApellidoM(),cliente.getCi(),cliente.getExtension(),cliente.getComplemento());
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseCclDto(null,null,null,null,null,null);
        }                
    }

    public String buscarNombreCliente(Long idCliente){
        ClienteDao cliente = clienteRepository.getReferenceById(idCliente);
        String response = cliente.getNombre()+' '+cliente.getApellidoP()+' '+cliente.getApellidoM(); 
        return response;

    }
}