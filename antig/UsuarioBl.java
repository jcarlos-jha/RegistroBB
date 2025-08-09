package com.example.optos.bl;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.optos.dto.RequestUDto;
import com.example.optos.dto.ResponseDto;
import com.example.optos.dto.ResponseIDto;
import com.example.optos.dto.ResponseLDDto;
import com.example.optos.dto.ResponseLUDto;
import com.example.optos.dto.ResponseUDto;
import com.example.optos.dto.ResponseUdDto;
import com.example.optos.entity.ContraseniaDao;
import com.example.optos.entity.UsuarioDao;
import com.example.optos.entity.repository.ContraseniaRepository;
import com.example.optos.entity.repository.RolRepository;
import com.example.optos.entity.repository.SucursalRepository;
import com.example.optos.entity.repository.UsuarioRepository;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.http.Method;

@Service
public class UsuarioBl {

    @Autowired
    private UsuarioRepository usuariorepository;
    @Autowired
    private ContraseniaRepository contraseniarepository;
    @Autowired
    private RolRepository rolRepository;
    @Autowired 
    private SucursalRepository sucursalrepository;
    @Autowired
    private MinioBl minioBl;
    @Autowired
    private MinioClient minioClient;
    @Autowired
    private LoginBl loginBl;
    @Autowired
    private RolBl rolBl;


    
    public ResponseUDto crearUsuario(RequestUDto request){
        try{
            UsuarioDao usuariofDao = usuariorepository.find(request.getNombre(), request.getApellidoP(), request.getApellidoM(), request.getCi(), request.getExtension());
            if(usuariofDao != null){
                Long idUsuario=usuariofDao.getIdUsuario();
                Boolean activo = usuariofDao.getStatus();
                String msg = "";
                if (activo) {
                    msg = "El usuario ya existe y esta activo";
                }else{
                    msg = "El usuario ya existe, esta inactivo";
                }
                return new ResponseUDto(null, null,activo,idUsuario, new ResponseDto(false, msg));
            }else{

                 // Guardar la imagen en Minio si está presente en la solicitud
                MultipartFile imagen = request.getImagen();
                String nombreArchivoEnMinio = null;
                if (imagen != null && !imagen.isEmpty()) {
                    nombreArchivoEnMinio = "foto_perfil_" + System.currentTimeMillis() + ".jpg"; // Genera un nombre único para el archivo
                    minioBl.saveFileToMinio(imagen, "icei", nombreArchivoEnMinio);
                }

                UsuarioDao usuarioDao = new UsuarioDao();
                ContraseniaDao contraseniaDao = new ContraseniaDao();
                usuarioDao.setNombre(request.getNombre());
                usuarioDao.setApellidoP(request.getApellidoP());
                usuarioDao.setApellidoM(request.getApellidoM());
                usuarioDao.setCi(request.getCi());
                usuarioDao.setExtension(request.getExtension());
                usuarioDao.setComplemento(request.getComplemento());
                usuarioDao.setTelefono(request.getTelefono());
                usuarioDao.setIdRol(request.getIdrol());
                usuarioDao.setIdSucursal(request.getIdsucursal());
                usuarioDao.setUsuario(generarUsername(request.getApellidoP(), request.getApellidoM(), request.getCi()));
                usuarioDao.setStatus(true);
                usuarioDao.setBloqueado(false);
                usuarioDao.setColor(generarColorUnico());
                usuarioDao.setFotoPerfil(nombreArchivoEnMinio);
                UsuarioDao usuarioGuardado = usuariorepository.save(usuarioDao);
                Long idUsuario = usuarioGuardado.getIdUsuario();
                String contrasenia = usuarioGuardado.getUsuario();
                contraseniaDao.setIdUsuario(idUsuario);
                contraseniaDao.setContrasenia(encriptar(contrasenia));
                contraseniaDao.setFechaCreacion(new Date());
                contraseniaDao.setStatus(true);
                contraseniarepository.save(contraseniaDao);

                return new ResponseUDto(contrasenia, contrasenia,null,null, new ResponseDto(true, "Usuario creado exitosamente"));
            }
        }catch (Exception e) {
            // Manejar la excepción
            e.printStackTrace(); // O haz algo más útil con la excepción
            return new ResponseUDto(null, null,null,null, new ResponseDto(false, "No se pudo crear el usuario"));
        }
    }

    private String generarUsername(String apellidoP, String apellidoM, String ci){
        // Tomar las iniciales de los apellidos
        String inicialPaterno = String.valueOf(apellidoP.charAt(0)).toLowerCase();
        String inicialMaterno = String.valueOf(apellidoM.charAt(0)).toLowerCase();
        
        // Tomar los primeros tres dígitos del CI
        String ciPrimerosTres = ci.substring(0, 3);
    
        // Generar un número aleatorio de dos dígitos
        Random rand = new Random();
        int sufijoAleatorio = rand.nextInt(90) + 10; // Para asegurar que tenga dos dígitos
    
        // Concatenar las iniciales con los primeros tres dígitos del CI y el sufijo aleatorio
        String username = inicialPaterno + inicialMaterno + ciPrimerosTres + sufijoAleatorio;
    
        return username;

    }
    private String encriptar(String contrasenia) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(contrasenia);
    }

   public ResponseDto bloquearUsuario(String usuario){
    try{
        UsuarioDao usuarioDao = usuariorepository.findByUsername(usuario);
        if(usuarioDao == null){
            return new ResponseDto(false, "Usuario no encontrado");
        }else{
            usuarioDao.setBloqueado(true);
            usuariorepository.save(usuarioDao);
            return new ResponseDto(true, "Usuario bloqueado exitosamente");
        }
    }catch (Exception e) {
        // Manejar la excepción
        e.printStackTrace(); // O haz algo más útil con la excepción
        return new ResponseDto(false, "No se pudo bloquear el usuario");
    }


   }

   public ResponseDto desbloquearUsuario(String usuario){
    try{
        UsuarioDao usuarioDao = usuariorepository.findByUsername(usuario);
        if(usuarioDao == null){
            return new ResponseDto(false, "Usuario no encontrado");
        }else{
            usuarioDao.setBloqueado(false);
            loginBl.restaurarContrasenia(usuarioDao.getIdUsuario());            
            usuariorepository.save(usuarioDao);
            return new ResponseDto(true, "Usuario desbloqueado exitosamente");
        }
    }catch (Exception e) {
        // Manejar la excepción
        e.printStackTrace(); // O haz algo más útil con la excepción
        return new ResponseDto(false, "No se pudo desbloquear el usuario");
    }

    
   }

   public ResponseDto actualizarUsuario(RequestUDto request, Long idUser){        
    try {    
        UsuarioDao usuario = usuariorepository.getReferenceById(idUser);        
        minioBl.deleteFileFromMinio("icei", usuario.getFotoPerfil());
        usuario.setNombre(request.getNombre());
        usuario.setApellidoP(request.getApellidoP());
        usuario.setApellidoM(request.getApellidoM());
        usuario.setCi(request.getCi());
        usuario.setComplemento(request.getComplemento());
        usuario.setExtension(request.getExtension());
        usuario.setTelefono(request.getTelefono());
        usuario.setIdRol(request.getIdrol());
        usuario.setIdSucursal(request.getIdsucursal());
         // Guardar la imagen en Minio si está presente en la solicitud
         MultipartFile imagen = request.getImagen();
         String nombreArchivoEnMinio = null;
         if (imagen != null && !imagen.isEmpty()) {
             nombreArchivoEnMinio = "foto_perfil_" + System.currentTimeMillis() + ".jpg"; // Genera un nombre único para el archivo
             minioBl.saveFileToMinio(imagen, "icei", nombreArchivoEnMinio);
         }
         usuario.setFotoPerfil(nombreArchivoEnMinio);
        usuariorepository.save(usuario);
        return new ResponseDto(true, "El usuario se actualizo de manera correcta");
    } catch (Exception e) {
        e.printStackTrace();
        return new ResponseDto(false, "Error al actualizar");
    }
    }

    public ResponseDto eliminarUsuario(Long id){
        try {            
            //usuariorepository.eliminaUsuario(id);
            UsuarioDao usuario = usuariorepository.getReferenceById(id);
            usuario.setStatus(false);
            usuariorepository.save(usuario);
            return new  ResponseDto(true, "Se elimino al usuario de manera correcta");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseDto(true, "Error al eliminar al usuario");
        }  
    }


    public List<ResponseLUDto> listarUsuarios(){
        try{
            List<UsuarioDao> usuarioDao = usuariorepository.allUsuarios();
            List<ResponseLUDto> responseLUDto = usuarioDao.stream().map(usuario -> new ResponseLUDto(usuario.getIdUsuario(),usuario.getNombre(),usuario.getApellidoP(),usuario.getApellidoM(),usuario.getUsuario(),usuario.getCi(),usuario.getExtension(),usuario.getComplemento(),usuario.getTelefono(),rolRepository.findNombreById(usuario.getIdRol()),sucursalrepository.findNombreById(usuario.getIdSucursal()),usuario.getBloqueado())).toList();
            return responseLUDto;

        }catch (Exception e){
            e.printStackTrace();
            return null;   
        }
    }

    public List<ResponseLDDto> listaDoctores(){
        try{
            List<UsuarioDao> usuarioDao = usuariorepository.allDoctores();
            List<ResponseLDDto> response = usuarioDao.stream().map(usuario -> new ResponseLDDto(usuario.getIdUsuario(),usuario.getNombre(),usuario.getApellidoP(),usuario.getApellidoM())).toList();
            return response;
        }catch (Exception e){
            e.printStackTrace();
            return null;   
        }
    }

    public ResponseUdDto datosUsuario(Long idUsuario){
        try{
            UsuarioDao usuarioDao = usuariorepository.getReferenceById(idUsuario);
            ResponseUdDto response = new ResponseUdDto(usuarioDao.getIdUsuario(),usuarioDao.getNombre(),usuarioDao.getApellidoP(),usuarioDao.getApellidoM(),rolBl.obtenerRol(usuarioDao.getIdRol()));
            return response;
        }catch (Exception e){
            e.printStackTrace();
            return null;   
        }
    }


    public ResponseIDto obtenerFotoPerfil(Long idUser)
    {
        try {
            UsuarioDao usuario = usuariorepository.getReferenceById(idUser);
            String bucketName = "icei";
            String objectName = usuario.getFotoPerfil();
            String url = minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(bucketName)
                            .object(objectName)
                            .expiry(1, TimeUnit.HOURS)
                            .build()
            );
            return new ResponseIDto(url, new ResponseDto(true, "Imagen obtenida exitosamente"));

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseIDto(null, new ResponseDto(false, "No se pudo obtener la imagen"));
            
        }
    }

    public ResponseDto activarUsuario(Long idUsuario){
        try {
            UsuarioDao usuario = usuariorepository.getReferenceById(idUsuario);
            usuario.setStatus(true);
            usuariorepository.save(usuario);
            loginBl.restaurarContrasenia(usuario.getIdUsuario());
            return new ResponseDto(true, "El usuario ha sido activado nuevamente de manera correcta");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseDto(false, "Error al volver a activar el usuario");
        }
    }

    public Long obtenerSucursal(Long idUsuario){
        try {
            UsuarioDao usuario = usuariorepository.getReferenceById(idUsuario);
            return usuario.getIdSucursal();                        
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String generarColorUnico() {
        Set<String> coloresExistentes = new HashSet<>(usuariorepository.findAllColors());
        Random random = new Random();
        String nuevoColor;
        do {
            nuevoColor = String.format("#%06x", random.nextInt(0xFFFFFF + 1));
        } while (coloresExistentes.contains(nuevoColor));
        return nuevoColor;
    }
    
    public String obtenerColor(long idUsuario){
        try {
            String color = usuariorepository.findColor(idUsuario);
            return color;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    public String buscarNombreUsuario(Long idUsuario){
        String response = usuariorepository.findNombreById(idUsuario); 
        return response;

    }

}
