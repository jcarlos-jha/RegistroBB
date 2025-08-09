package com.example.optos.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "opcionesTratamiento")
public class OpcionesTratamientoDao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idOpcionesTratamiento")
    private Long idOpcionesTratamiento;

    @Column(name = "idTratamiento")
    private Long idTratamiento;

    @Column(name = "opcion")
    private String opcion;

    @ManyToOne
    @JoinColumn(name = "idTratamiento", insertable = false, updatable = false)
    private TratamientoDao tratamiento;

    @OneToMany(mappedBy = "opcionesTratamiento")
    private List<OrdenTratamientoDao> ordenTratamiento;
    
}
