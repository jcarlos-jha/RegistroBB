package com.example.optos.bl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.optos.dto.RequestLOTDto;
import com.example.optos.dto.RequestOTDto;
import com.example.optos.dto.ResponseDto;
import com.example.optos.dto.ResponseLOTDto;
import com.example.optos.dto.ResponseLTODto;
import com.example.optos.dto.responseOTDto;
import com.example.optos.entity.MonturaDao;
import com.example.optos.entity.OrdenTrabajoDao;
import com.example.optos.entity.OrdenTratamientoDao;
import com.example.optos.entity.repository.IndicesRefraccionRepository;
import com.example.optos.entity.repository.MaterialOrdenRepository;
import com.example.optos.entity.repository.MonturaRepository;
import com.example.optos.entity.repository.OpcionTipoLenteRepository;
import com.example.optos.entity.repository.OrdenTrabajoRepository;
import com.example.optos.entity.repository.OrdenTratamientoRepository;
import com.example.optos.entity.repository.TipoLenteRepository;

@Service
public class OrdenTrabajoBl {

    @Autowired
    private OrdenTrabajoRepository ordenTrabajoRepository;
    @Autowired
    private OrdenTratamientoRepository ordenTratamientoRepository;
    @Autowired
    private MaterialOrdenRepository materialOrdenRepository;
    @Autowired 
    private IndicesRefraccionRepository indicesRefraccionRepository;
    @Autowired
    private TipoLenteRepository tipoLenteRepository;
    @Autowired
    private OpcionTipoLenteRepository opcionTipoLenteRepository;
    @Autowired
    private MonturaBl montura;
    @Autowired
    private HistorialClinicoBl historialClinicoBl;
    @Autowired
    private MonturaRepository monturaRepository;
    @Autowired
    private ClienteBl clienteBl;
    @Autowired
    private sucursalBl sucursalBl;
    @Autowired
    private UsuarioBl usuarioBl;

    public ResponseDto crearOrdenTrabajo(RequestOTDto request){
        try{
            OrdenTrabajoDao ordenTrabajoDao = new OrdenTrabajoDao();
            ordenTrabajoDao.setIdHistorialClinico(request.getIdHistorialClinico());
            ordenTrabajoDao.setIdMontura(request.getIdMontura());
            ordenTrabajoDao.setDistanciaLente(request.getDistanciaLente());
            ordenTrabajoDao.setIdMaterialOrden(request.getIdMaterialOrden());
            ordenTrabajoDao.setIdIndicesRefraccion(request.getIdIndiceRefraccion());
            ordenTrabajoDao.setIdTipoLente(request.getIdTipoLente());
            ordenTrabajoDao.setStatus(true);
            ordenTrabajoDao.setIdOpcionTipoLente(request.getIdOpcionTipoLente());
            ordenTrabajoDao.setIdSucursal(request.getIdSucursal());
            ordenTrabajoDao.setObservacion(request.getObservacion()); 
            ordenTrabajoDao.setFechaCreacion(new Date());
            ordenTrabajoDao.setFechaEntrega(request.getFechaEntrega());
            ordenTrabajoDao.setCosto(request.getCosto());
            ordenTrabajoDao.setDescuento(request.getDescuento());
            ordenTrabajoDao.setDescripcionDescuento(request.getDescripcionDescuento());
            ordenTrabajoDao.setACuenta(request.getACuenta());
            ordenTrabajoDao.setSaldo(request.getSaldo());
            ordenTrabajoDao.setTotal(request.getTotal());
            ordenTrabajoDao.setHoraEntrega(request.getHoraEntrega());
            ordenTrabajoDao.setStatus(true);
            ordenTrabajoDao.setEntregado(false);
            OrdenTrabajoDao ordenTrabajoNuevo = ordenTrabajoRepository.save(ordenTrabajoDao);
            Long idOrdenTrabajo = ordenTrabajoNuevo.getIdOrdenTrabajo();

            List<RequestLOTDto> requestLOTLista = request.getRequestLOT();
            for(RequestLOTDto requestLOTDto : requestLOTLista){
                OrdenTratamientoDao ordenTratamientoDao = new OrdenTratamientoDao();
                ordenTratamientoDao.setIdOrdenTrabajo(idOrdenTrabajo);
                ordenTratamientoDao.setIdTratamiento(requestLOTDto.getIdTratamiento());
                ordenTratamientoDao.setIdOpcionesTratamiento(requestLOTDto.getIdOpcionesTratamiento());
                ordenTratamientoRepository.save(ordenTratamientoDao);
            }

            int stock = monturaRepository.stock(request.getIdMontura());
            if(stock == 0){
                return new ResponseDto(false, "No hay stock de la montura seleccionada");
            }{
                int nstock = stock - 1;
                MonturaDao monturaDao = monturaRepository.getReferenceById(request.getIdMontura());
                monturaDao.setCantidad(nstock);
                monturaRepository.save(monturaDao);
                return new ResponseDto(true, "Orden de trabajo creada correctamente");      
            }                  
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseDto(false, "Error al crear la orden de trabajo");            
        }
    }

    public ResponseDto actualizarordenTrabajo(Long idOrdenTrabajo,RequestOTDto request){
        try {
            OrdenTrabajoDao ordenTrabajo = ordenTrabajoRepository.getReferenceById(idOrdenTrabajo);
            ordenTrabajo.setIdHistorialClinico(request.getIdHistorialClinico());
            ordenTrabajo.setIdMontura(request.getIdMontura());
            ordenTrabajo.setDistanciaLente(request.getDistanciaLente());
            ordenTrabajo.setIdMaterialOrden(request.getIdMaterialOrden());
            ordenTrabajo.setIdIndicesRefraccion(request.getIdIndiceRefraccion());
            ordenTrabajo.setIdTipoLente(request.getIdTipoLente());
            ordenTrabajo.setIdOpcionTipoLente(request.getIdOpcionTipoLente());
            ordenTrabajo.setIdSucursal(request.getIdSucursal());
            ordenTrabajo.setObservacion(request.getObservacion());
            ordenTrabajo.setFechaCreacion(new Date());
            ordenTrabajo.setFechaEntrega(request.getFechaEntrega());
            ordenTrabajo.setCosto(request.getCosto());
            ordenTrabajo.setDescuento(request.getDescuento());
            ordenTrabajo.setDescripcionDescuento(request.getDescripcionDescuento());
            ordenTrabajo.setACuenta(request.getACuenta());
            ordenTrabajo.setSaldo(request.getSaldo());
            ordenTrabajo.setSaldo(request.getSaldo());
            ordenTrabajo.setTotal(request.getTotal());
            ordenTrabajo.setStatus(true);
            ordenTrabajo.setHoraEntrega(request.getHoraEntrega());
            ordenTrabajoRepository.save(ordenTrabajo);            
            ordenTratamientoRepository.deletebyOrdenTrabajo(idOrdenTrabajo);
            List<RequestLOTDto> requestLOTLista = request.getRequestLOT();
            for(RequestLOTDto requestLOTDto : requestLOTLista){
                OrdenTratamientoDao ordenTratamientoDao = new OrdenTratamientoDao();
                ordenTratamientoDao.setIdOrdenTrabajo(idOrdenTrabajo);
                ordenTratamientoDao.setIdTratamiento(requestLOTDto.getIdTratamiento());
                ordenTratamientoDao.setIdOpcionesTratamiento(requestLOTDto.getIdOpcionesTratamiento());
                ordenTratamientoRepository.save(ordenTratamientoDao);
            }
            return new ResponseDto(true, "Orden de trabajo actualizada de manera correcta");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseDto(false, "Error al actualizar la orden de trabajo");
        }
    }

    public ResponseDto eliminarOrdenTrabajo(Long idOrdenTrabajo){
        try{
            int eliminado = ordenTratamientoRepository.deletebyOrdenTrabajo(idOrdenTrabajo);
            if(eliminado > 0){
                OrdenTrabajoDao ordenTrabajo = ordenTrabajoRepository.getReferenceById(idOrdenTrabajo);
                Long idMontura = ordenTrabajo.getIdMontura();
                int stock = monturaRepository.stock(idMontura);
                int nstock = stock + 1;
                MonturaDao monturaDao = monturaRepository.getReferenceById(idMontura);
                monturaDao.setCantidad(nstock);
                monturaRepository.save(monturaDao);
                ordenTrabajoRepository.deleteById(idOrdenTrabajo);
                return new ResponseDto(true, "Orden de trabajo eliminada correctamente");
            }else{
                return new ResponseDto(false, "Error al eliminar la orden de trabajo");
            }
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseDto(false, "Error al eliminar la orden de trabajo");
        }
    }

    public ResponseDto cambiarEstadoHecho(Long idOrdenTrabajo){
        try{
            OrdenTrabajoDao ordenTrabajoDao = ordenTrabajoRepository.getReferenceById(idOrdenTrabajo);
            ordenTrabajoDao.setStatus(false);
            ordenTrabajoRepository.save(ordenTrabajoDao);
            return new ResponseDto(true, "Estado de la Orden de Trabajo cambiada a Hecho");
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseDto(false, "Error al cambiar el estado de la orden de trabajo");
        }
    }
    public ResponseDto cambiarEstadoPendiente(Long idOrdenTrabajo){
        try{
            OrdenTrabajoDao ordenTrabajoDao = ordenTrabajoRepository.getReferenceById(idOrdenTrabajo);
            ordenTrabajoDao.setStatus(true);
            ordenTrabajoRepository.save(ordenTrabajoDao);
            return new ResponseDto(true, "Estado de la Orden de Trabajo cambiada a Pendiente");
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseDto(false, "Error al cambiar el estado de la orden de trabajo");
        }
    }

    public ResponseDto cambiarEstadoEntregado(Long idOrdenTrabajo, Long idUsuario){
        try{
            OrdenTrabajoDao ordenTrabajoDao = ordenTrabajoRepository.getReferenceById(idOrdenTrabajo);
            ordenTrabajoDao.setEntregado(true);
            ordenTrabajoDao.setFechaEntregaReal(new Date());
            ordenTrabajoDao.setIdUsuario(idUsuario);
            ordenTrabajoRepository.save(ordenTrabajoDao);
            return new ResponseDto(true, "Estado de la Orden de Trabajo cambiada a Entregado");
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseDto(false, "Error al cambiar el estado de la orden de trabajo");
        }
    }

    public List<responseOTDto> obtenerOrdenTrabajo(Long idHistorial){
        try {            
            List<OrdenTrabajoDao> ordenTrabajoD = ordenTrabajoRepository.getbyIdHistorialClinico(idHistorial);            
            List<responseOTDto> response = ordenTrabajoD.stream().map(orden -> new responseOTDto(orden.getIdOrdenTrabajo(), orden.getIdHistorialClinico(), orden.getIdMontura(), orden.getDistanciaLente(), orden.getIdMaterialOrden(),materialOrdenRepository.getNombrebyId(orden.getIdMaterialOrden()), orden.getIdIndicesRefraccion(),
                                                                        indicesRefraccionRepository.getIndiceById(orden.getIdIndicesRefraccion()), orden.getIdTipoLente(),tipoLenteRepository.getDescripcionbyId(orden.getIdTipoLente()), orden.getIdOpcionTipoLente(), opcionTipoLenteRepository.getDescripcionbyId(orden.getIdOpcionTipoLente()),
                                                                        orden.getIdSucursal(),orden.getFechaCreacion(),orden.getFechaEntrega(),orden.getFechaEntregaReal(),
                                                                        orden.getCosto(),orden.getDescuento(),orden.getDescripcionDescuento(),orden.getACuenta(),orden.getSaldo(),orden.getTotal(),orden.getStatus(),orden.getEntregado(),orden.getObservacion(),orden.getHoraEntrega(),
                                                                        null,
                                                                        sucursalBl.datosSucursal(orden.getIdSucursal()),
                                                                        montura.obtenerDatosMontura(orden.getIdMontura()),
                                                                        clienteBl.obtenerDatosCliente(historialClinicoBl.getIdCliente(idHistorial)),historialClinicoBl.obtenerHistorial(idHistorial),
                                                                        ordenTrabajoRepository.getListTratamientos(orden.getIdOrdenTrabajo()).stream().map(tratamiento -> new ResponseLTODto(tratamiento.getIdTratamiento(),tratamiento.getNombre(),
                                                                        ordenTrabajoRepository.getListOpcionTratamiento(tratamiento.getIdTratamiento(),orden.getIdOrdenTrabajo()).stream().map(opcionTratamiento -> new ResponseLOTDto(opcionTratamiento.getIdOpcionesTratamiento(),opcionTratamiento.getOpcion())).toList())).toList())
                                                                        ).toList();
            return response;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    //Lista de ordenes de Trabajo pendiantes --> Laboratista 
    public List<responseOTDto> listarOrdenTrabajoPendiente(){
        try {
        List<OrdenTrabajoDao> ordenTrabajoD = ordenTrabajoRepository.getOrdenTrabajo();
        List<responseOTDto> response = ordenTrabajoD.stream().map(orden -> new responseOTDto(orden.getIdOrdenTrabajo(), orden.getIdHistorialClinico(), orden.getIdMontura(),orden.getDistanciaLente(), orden.getIdMaterialOrden(),materialOrdenRepository.getNombrebyId(orden.getIdMaterialOrden()), orden.getIdIndicesRefraccion(),
                                                                    indicesRefraccionRepository.getIndiceById(orden.getIdIndicesRefraccion()), orden.getIdTipoLente(),tipoLenteRepository.getDescripcionbyId(orden.getIdTipoLente()), orden.getIdOpcionTipoLente(), opcionTipoLenteRepository.getDescripcionbyId(orden.getIdOpcionTipoLente()),
                                                                    orden.getIdSucursal(),orden.getFechaCreacion(),orden.getFechaEntrega(),orden.getFechaEntregaReal(),
                                                                    orden.getCosto(),orden.getDescuento(),orden.getDescripcionDescuento(),orden.getACuenta(),orden.getSaldo(),orden.getTotal(),orden.getStatus(),orden.getEntregado(),orden.getObservacion(),orden.getHoraEntrega(),
                                                                    null,
                                                                    sucursalBl.datosSucursal(orden.getIdSucursal()),
                                                                    montura.obtenerDatosMontura(orden.getIdMontura()),
                                                                    clienteBl.obtenerDatosCliente(historialClinicoBl.getIdCliente(orden.getIdHistorialClinico())),historialClinicoBl.obtenerHistorial(orden.getIdHistorialClinico()),
                                                                    ordenTrabajoRepository.getListTratamientos(orden.getIdOrdenTrabajo()).stream().map(tratamiento -> new ResponseLTODto(tratamiento.getIdTratamiento(),tratamiento.getNombre(),
                                                                    ordenTrabajoRepository.getListOpcionTratamiento(tratamiento.getIdTratamiento(),orden.getIdOrdenTrabajo()).stream().map(opcionTratamiento -> new ResponseLOTDto(opcionTratamiento.getIdOpcionesTratamiento(),opcionTratamiento.getOpcion())).toList())).toList())
                                                                    ).toList();
            return response;            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //lista de ordenes trabajo Finalizadas --> Laboratista (Historial)
    public List<responseOTDto> listarOrdenTrabajoCompletados(){
        try {
        List<OrdenTrabajoDao> ordenTrabajoD = ordenTrabajoRepository.getOrdenTrabajoCompletados();
        List<responseOTDto> response = ordenTrabajoD.stream().map(orden -> new responseOTDto(orden.getIdOrdenTrabajo(), orden.getIdHistorialClinico(), orden.getIdMontura(), orden.getDistanciaLente(), orden.getIdMaterialOrden(),materialOrdenRepository.getNombrebyId(orden.getIdMaterialOrden()), orden.getIdIndicesRefraccion(),
                                                                    indicesRefraccionRepository.getIndiceById(orden.getIdIndicesRefraccion()), orden.getIdTipoLente(),tipoLenteRepository.getDescripcionbyId(orden.getIdTipoLente()), orden.getIdOpcionTipoLente(), opcionTipoLenteRepository.getDescripcionbyId(orden.getIdOpcionTipoLente()),
                                                                    orden.getIdSucursal(),orden.getFechaCreacion(),orden.getFechaEntrega(),orden.getFechaEntregaReal(),
                                                                    orden.getCosto(),orden.getDescuento(),orden.getDescripcionDescuento(),orden.getACuenta(),orden.getSaldo(),orden.getTotal(),orden.getStatus(),orden.getEntregado(),orden.getObservacion(),orden.getHoraEntrega(),
                                                                    null,
                                                                    sucursalBl.datosSucursal(orden.getIdSucursal()),
                                                                    montura.obtenerDatosMontura(orden.getIdMontura()),
                                                                    clienteBl.obtenerDatosCliente(historialClinicoBl.getIdCliente(orden.getIdHistorialClinico())),historialClinicoBl.obtenerHistorial(orden.getIdHistorialClinico()),
                                                                    ordenTrabajoRepository.getListTratamientos(orden.getIdOrdenTrabajo()).stream().map(tratamiento -> new ResponseLTODto(tratamiento.getIdTratamiento(),tratamiento.getNombre(),
                                                                    ordenTrabajoRepository.getListOpcionTratamiento(tratamiento.getIdTratamiento(),orden.getIdOrdenTrabajo()).stream().map(opcionTratamiento -> new ResponseLOTDto(opcionTratamiento.getIdOpcionesTratamiento(),opcionTratamiento.getOpcion())).toList())).toList())
                                                                    ).toList();
            return response;            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
        
    public List<responseOTDto> listarOrdenTrabajoEntregadas(){
        try {
            List<OrdenTrabajoDao> ordenTrabajoD = ordenTrabajoRepository.getOrdenTrabajoEntregadas();
            List<responseOTDto> response = ordenTrabajoD.stream().map(orden -> new responseOTDto(orden.getIdOrdenTrabajo(), orden.getIdHistorialClinico(), orden.getIdMontura(), orden.getDistanciaLente(), orden.getIdMaterialOrden(),materialOrdenRepository.getNombrebyId(orden.getIdMaterialOrden()), orden.getIdIndicesRefraccion(),
                                                                    indicesRefraccionRepository.getIndiceById(orden.getIdIndicesRefraccion()), orden.getIdTipoLente(),tipoLenteRepository.getDescripcionbyId(orden.getIdTipoLente()), orden.getIdOpcionTipoLente(), opcionTipoLenteRepository.getDescripcionbyId(orden.getIdOpcionTipoLente()),
                                                                    orden.getIdSucursal(),orden.getFechaCreacion(),orden.getFechaEntrega(),orden.getFechaEntregaReal(),
                                                                    orden.getCosto(),orden.getDescuento(),orden.getDescripcionDescuento(),orden.getACuenta(),orden.getSaldo(),orden.getTotal(),orden.getStatus(),orden.getEntregado(),orden.getObservacion(),orden.getHoraEntrega(),
                                                                        usuarioBl.datosUsuario(orden.getIdUsuario()),
                                                                    sucursalBl.datosSucursal(orden.getIdSucursal()),
                                                                    montura.obtenerDatosMontura(orden.getIdMontura()),
                                                                    clienteBl.obtenerDatosCliente(historialClinicoBl.getIdCliente(orden.getIdHistorialClinico())),historialClinicoBl.obtenerHistorial(orden.getIdHistorialClinico()),
                                                                    ordenTrabajoRepository.getListTratamientos(orden.getIdOrdenTrabajo()).stream().map(tratamiento -> new ResponseLTODto(tratamiento.getIdTratamiento(),tratamiento.getNombre(),
                                                                    ordenTrabajoRepository.getListOpcionTratamiento(tratamiento.getIdTratamiento(),orden.getIdOrdenTrabajo()).stream().map(opcionTratamiento -> new ResponseLOTDto(opcionTratamiento.getIdOpcionesTratamiento(),opcionTratamiento.getOpcion())).toList())).toList())
                                                                    ).toList();
            return response;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
