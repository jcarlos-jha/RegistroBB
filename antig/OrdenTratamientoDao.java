package com.example.optos.entity;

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
@Table(name = "ordenTratamiento")
public class OrdenTratamientoDao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idOrdenTratamiento")
    private Long idOrdenTratamiento;

    @Column(name = "idOrdenTrabajo")
    private Long idOrdenTrabajo;

    @Column(name = "idTratamiento")
    private Long idTratamiento;

    @Column(name = "idOpcionesTratamiento")
    private Long idOpcionesTratamiento;

    @ManyToOne
    @JoinColumn(name = "idOrdenTrabajo", insertable = false, updatable = false)
    private OrdenTrabajoDao ordenTrabajo;

    @ManyToOne
    @JoinColumn(name = "idTratamiento", insertable = false, updatable = false)
    private TratamientoDao tratamiento;

    @ManyToOne
    @JoinColumn(name = "idOpcionesTratamiento", insertable = false, updatable = false)
    private OpcionesTratamientoDao opcionesTratamiento;



    
}
