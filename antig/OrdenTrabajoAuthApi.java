package com.example.optos.api;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.optos.bl.OrdenTrabajoBl;
import com.example.optos.dto.RequestOTDto;
import com.example.optos.dto.ResponseDto;
import com.example.optos.dto.responseOTDto;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/protegida/ordenTrabajo")
public class OrdenTrabajoAuthApi {

    private final OrdenTrabajoBl ordenTrabajoBl;
    @Autowired
    public OrdenTrabajoAuthApi(OrdenTrabajoBl ordenTrabajoBl) {
        this.ordenTrabajoBl = ordenTrabajoBl;
    }

    @PostMapping("/crear")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')")
    public ResponseEntity<ResponseDto> crearOrdenTrabajo(
        @RequestBody RequestOTDto request
    ) {
        ResponseDto responseDto = ordenTrabajoBl.crearOrdenTrabajo(request);
    return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/actualizar")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')")
    public ResponseEntity<ResponseDto> actualizar(@RequestParam(name = "idOrdenTrabajo") Long idOrdenTrabajo, @RequestBody RequestOTDto request){
        ResponseDto response = ordenTrabajoBl.actualizarordenTrabajo(idOrdenTrabajo, request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/cambiarEstado/hecho")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public ResponseEntity<ResponseDto> cambiarEstadoOrdenTrabajo(@RequestParam(name = "idOrdenTrabajo") Long idOrdenTrabajo){
        ResponseDto response = ordenTrabajoBl.cambiarEstadoHecho(idOrdenTrabajo);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/cambiarEstado/pendiente")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public ResponseEntity<ResponseDto> cambiarEstadoOrdenTrabajoP(@RequestParam(name = "idOrdenTrabajo") Long idOrdenTrabajo){
        ResponseDto response = ordenTrabajoBl.cambiarEstadoPendiente(idOrdenTrabajo);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/cambiarEstado/entregado")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public ResponseEntity<ResponseDto> cambiarEstadoEntregado(@RequestParam(name = "idOrdenTrabajo") Long idOrdenTrabajo, @RequestParam(name = "idUsuario") Long idUsuario ){
        ResponseDto response = ordenTrabajoBl.cambiarEstadoEntregado(idOrdenTrabajo, idUsuario);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping(path = "/eliminar")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')")
    public ResponseEntity<ResponseDto> eliminarOrdenTrabajo(
        @RequestParam(name = "idOrdenTrabajo") Long idOrdenTrabajo
        ){
        ResponseDto responseDto = ordenTrabajoBl.eliminarOrdenTrabajo(idOrdenTrabajo);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping(path = "/listarHistorial")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public List<responseOTDto> ObtenerOrdenTrabajo(@RequestParam(name = "idHistorial") Long idHistorial) {        
        return ordenTrabajoBl.obtenerOrdenTrabajo(idHistorial);
    }

    
    @GetMapping(path = "listarOrdenTrabajoPendientes")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public List<responseOTDto> listarPendientes() {
        return ordenTrabajoBl.listarOrdenTrabajoPendiente();
    }
    
    @GetMapping(path = "listarOrdenTrabajoCompletados")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public List<responseOTDto> listarOrdendesCompletadas() {
        return ordenTrabajoBl.listarOrdenTrabajoCompletados();
    }

    @GetMapping(path = "listaOrdenTrabajoentregadas")
    @PreAuthorize("hasAuthority('SuperUsuario') OR hasAuthority('Doctor') OR hasAuthority('Vendedor')  OR hasAuthority('Laboratorista')")
    public List<responseOTDto> listaOrdenTrabajoEntregadas(){
        List<responseOTDto> response = ordenTrabajoBl.listarOrdenTrabajoEntregadas();
        return response;
    }

}
