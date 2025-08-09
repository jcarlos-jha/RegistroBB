package com.example.optos.entity;

import java.sql.Date;
import java.sql.Time;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "cita")
public class CitaDao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCita")
    private Long idCita;

    @Column(name = "idCliente")
    private Long idCliente;

    @Column(name = "idSucursal")
    private Long idSucursal;

    @Column(name = "idUsuario")
    private Long idUsuario;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "fechaCita")
    private Date fechaCita;

    @Column(name = "horaInicio")
    private Time horaInicio;

    @Column(name = "horaFin")
    private Time horaFin;

    @ManyToOne
    @JoinColumn(name = "idCliente", insertable = false, updatable = false)
    private ClienteDao cliente;

    @ManyToOne
    @JoinColumn(name = "idSucursal", insertable = false, updatable = false)
    private SucursalDao sucursal;

    @ManyToOne
    @JoinColumn(name = "idUsuario", insertable = false, updatable = false)
    private UsuarioDao usuario;

}
