package com.example.optos.api;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.optos.bl.UsuarioBl;
import com.example.optos.dto.RequestUDto;
import com.example.optos.dto.ResponseDto;
import com.example.optos.dto.ResponseLDDto;
import com.example.optos.dto.ResponseLUDto;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/protegida/usuario")
public class UsuarioAuthApi {
    
    private final UsuarioBl usuarioBl;
    public UsuarioAuthApi(UsuarioBl usuarioBl) {
        this.usuarioBl = usuarioBl;
    }

    @PutMapping(path = "/actualizar")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor')")
    public ResponseEntity<ResponseDto> actualizarUsuario(
        @RequestParam("nombre") String nombre,
        @RequestParam("apellidoP") String apellidoP,
        @RequestParam("apellidoM") String apellidoM,
        @RequestParam("ci") String ci,
        @RequestParam("extension") String extension,
        @RequestParam("complemento") String complemento,
        @RequestParam("telefono") String telefono,
        @RequestParam("idrol") Long idrol,
        @RequestParam("idsucursal") Long idsucursal,
        @RequestParam("imagen") MultipartFile imagen,
        @RequestParam(name = "idUsuario") Long idUsuario
        ){
        RequestUDto request = new RequestUDto(nombre, apellidoP, apellidoM, ci, extension, complemento, telefono, idrol, idsucursal, imagen);
        ResponseDto responseDto = usuarioBl.actualizarUsuario(request, idUsuario);
        return ResponseEntity.ok(responseDto);
    }  

    @PutMapping(value = "/eliminar")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor')")
    public ResponseEntity<ResponseDto> eliminarUsuario(
        @RequestParam(name = "idUsuario") Long idUsuario
    ) {
        ResponseDto responseDto = usuarioBl.eliminarUsuario(idUsuario);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping(path = "/listar")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor')")
    public List<ResponseLUDto> listarUsuarios(){
        return usuarioBl.listarUsuarios();
    }

    @GetMapping(path = "/listarDoctores")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')")
    public List<ResponseLDDto> listarDoctores(){
        return usuarioBl.listaDoctores();
    }

    @GetMapping("/obtenerSucursal")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public Long obtenerSucursal(@RequestParam(name = "idUsuario") Long idUsuario){
        return usuarioBl.obtenerSucursal(idUsuario);
    }

}
