package com.example.optos.entity.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.optos.entity.UsuarioDao;

public interface UsuarioRepository  extends JpaRepository<UsuarioDao, Long>{

    @Query("SELECT u FROM UsuarioDao u WHERE u.usuario = :usuario")
    UsuarioDao findByUsername(String usuario);

    @Query("SELECT CONCAT(u.nombre, ' ', u.apellidoP, ' ', u.apellidoM) FROM UsuarioDao u WHERE u.idUsuario = :idUsuario")
    String findNombreById(Long idUsuario);

    @Query("SELECT u FROM UsuarioDao u WHERE u.nombre = :nombre AND u.apellidoP = :apellidoP AND u.apellidoM = :apellidoM AND u.ci = :ci AND u.extension = :extension")
    UsuarioDao find(String nombre, String apellidoP, String apellidoM, String ci,String extension);

    @Query("SELECT u.idUsuario FROM UsuarioDao u WHERE u.usuario = :usuario")
    Long findId(String usuario);


    @Query("SELECT u FROM UsuarioDao u WHERE u.status = true")
    List<UsuarioDao> allUsuarios();
    
    @Query("SELECT u FROM UsuarioDao u WHERE u.status = true AND u.idRol = 2")
    List<UsuarioDao> allDoctores();
    
    @Query("SELECT u.color FROM UsuarioDao u")
    List<String> findAllColors();

    @Query("SELECT u.color FROM UsuarioDao u WHERE u.idUsuario = :idUsusario")
    String findColor(Long idUsusario);
}

    


