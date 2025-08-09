package com.example.optos.entity;

import java.sql.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "cliente")
public class ClienteDao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCliente")
    private Long idCliente;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellidoP")
    private String apellidoP;

    @Column(name = "apellidoM")
    private String apellidoM;

    @Column(name = "ci")
    private String ci;

    @Column(name = "extension", length = 3)
    private String extension;

    @Column(name = "complemento")
    private String complemento;

    @Column(name = "fechaNacimiento")
    private Date fechaNacimiento;

    @Column(name = "genero", length = 2)
    private String genero;

    @Column(name = "telefono")
    private String telefono;
    
    @Column(name = "telefonoReferencia")
    private String telefonoReferencia;

    @Column(name = "direccionDomicilio")
    private String direccionDomicilio;
    
    @Column(name = "direccionTrabajo")
    private String direccionTrabajo;

    @Column(name = "ocupacion")
    private String ocupacion;    
    
    @Column(name = "status")
    private Boolean status = true;

    @OneToMany(mappedBy = "cliente")
    private List<ConsultaDao> consulta;

    @OneToMany(mappedBy = "cliente")
    private List<CitaDao> cita;
}
