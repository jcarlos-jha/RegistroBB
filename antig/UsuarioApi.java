package com.example.optos.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.optos.bl.UsuarioBl;
import com.example.optos.dto.RequestUDto;
import com.example.optos.dto.ResponseDto;
import com.example.optos.dto.ResponseIDto;
import com.example.optos.dto.ResponseUDto;
import org.springframework.http.MediaType;


@RestController
@RequestMapping("/desprotegida/usuario")
public class UsuarioApi {

    private final UsuarioBl usuarioBl;
    @Autowired
    public UsuarioApi(UsuarioBl usuarioBl) {
        this.usuarioBl = usuarioBl;
    }

    @PostMapping(value = "/crear", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseUDto> registrar(
        @RequestParam("nombre") String nombre,
        @RequestParam("apellidoP") String apellidoP,
        @RequestParam("apellidoM") String apellidoM,
        @RequestParam("ci") String ci,
        @RequestParam("extension") String extension,
        @RequestParam("complemento") String complemento,
        @RequestParam("telefono") String telefono,
        @RequestParam("idrol") Long idrol,
        @RequestParam("idsucursal") Long idsucursal,
        @RequestParam("imagen") MultipartFile imagen
    ) {
    RequestUDto request = new RequestUDto(nombre, apellidoP, apellidoM, ci, extension, complemento, telefono, idrol, idsucursal, imagen);
    ResponseUDto responseUDto = usuarioBl.crearUsuario(request);
    return ResponseEntity.ok(responseUDto);
    }

    @PutMapping("/bloquear")
    public ResponseEntity<ResponseDto> bloquearUsuario(
        @RequestParam(name = "usuario") String usuario
    ) {
    ResponseDto responseDto = usuarioBl.bloquearUsuario(usuario);
    return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/desbloquear")
    public ResponseEntity<ResponseDto> desbloquearUsuario(
        @RequestParam(name = "usuario") String usuario
    ) {
    ResponseDto responseDto = usuarioBl.desbloquearUsuario(usuario);
    return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/fotoPerfil")
    public  ResponseIDto obtenerFotoPerfil(
       @RequestParam(name = "idUsuario") Long idUsuario
    ){
        return usuarioBl.obtenerFotoPerfil(idUsuario);
    }

    @PutMapping("/activar")
    public ResponseEntity<ResponseDto> ActivarUsuario(@RequestParam Long idUsuario) {  
        ResponseDto response = usuarioBl.activarUsuario(idUsuario);
        return ResponseEntity.ok(response);
    }
    
}
