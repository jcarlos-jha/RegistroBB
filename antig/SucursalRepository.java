package com.example.optos.entity.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.optos.entity.SucursalDao;

public interface SucursalRepository extends JpaRepository<SucursalDao, Long>{        
    @Query("SELECT s.nombre FROM SucursalDao s WHERE s.idSucursal = :idSucursal AND s.status = true")
    String findNombreById(Long idSucursal);

    @Query("SELECT r FROM SucursalDao r WHERE r.status = true")
    List<SucursalDao> allSucursales();

    @Query("SELECT CASE WHEN EXISTS (SELECT 1 FROM UsuarioDao u WHERE u.idSucursal = :idSucursal) OR EXISTS (SELECT 1 FROM OrdenTrabajoDao ot WHERE ot.idSucursal = :idSucursal)  OR EXISTS (SELECT 1 FROM MonturaDao mon WHERE mon.idSucursal = :idSucursal) THEN TRUE ELSE FALSE END AS existencia")
    boolean verifica(Long idSucursal);
}
