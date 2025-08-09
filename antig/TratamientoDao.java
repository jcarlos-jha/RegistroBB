package com.example.optos.entity;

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
@Table(name = "tratamiento")
public class TratamientoDao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idTratamiento")
    private Long idTratamiento;

    @Column(name = "nombre")
    private String nombre;

    @OneToMany(mappedBy = "tratamiento")
    private List<OpcionesTratamientoDao> opcionesTratamiento;

    @OneToMany(mappedBy = "tratamiento")
    private List<OrdenTratamientoDao> ordenTratamiento;
    
}
