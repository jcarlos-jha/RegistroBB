package com.example.optos.entity;

import java.util.List;

import jakarta.persistence.*;


@Entity
@Table(name = "usuario")
public class UsuarioDao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idUsuario")
    private Long idUsuario;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellidoP")
    private String apellidoP;

    @Column(name = "apellidoM")
    private String apellidoM;

    @Column(name = "ci")
    private String ci;

    @Column(name = "extension")
    private String extension;

    @Column(name = "complemento")
    private String complemento;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "idRol")
    private Long idRol;

    @Column(name = "idSucursal")
    private Long idSucursal;

    @Column(name = "usuario")
    private String usuario;

    @Column(name = "status")
    private Boolean status=true;

    @Column(name = "bloqueado")
    private Boolean bloqueado=false;

    @Column(name = "color")
    private String color;

    @Column(name = "fotoPerfil") // Ajustar el tamaño máximo si es necesario
    private String fotoPerfil;


    @ManyToOne
    @JoinColumn(name = "idRol", insertable = false, updatable = false)
    private RolDao rol;

    @ManyToOne
    @JoinColumn(name = "idSucursal", insertable = false, updatable = false)
    private SucursalDao sucursal;

    @OneToMany(mappedBy = "usuario")
    private List<ContraseniaDao> contrasenia;

    @OneToMany(mappedBy = "usuario")
    private List<RespuestaSeguridadDao> respuestaSeguridad;

    @OneToMany(mappedBy = "usuario")
    private List<CitaDao> cita;

    @OneToMany(mappedBy = "usuario")
    private List<OrdenTrabajoDao> ordenTrabajo;

    // Getters y setters para idUsuario
    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    // Getters y setters para nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getters y setters para apellidoP
    public String getApellidoP() {
        return apellidoP;
    }

    public void setApellidoP(String apellidoP) {
        this.apellidoP = apellidoP;
    }

    // Getters y setters para apellidoM
    public String getApellidoM() {
        return apellidoM;
    }

    public void setApellidoM(String apellidoM) {
        this.apellidoM = apellidoM;
    }

    // Getters y setters para ci
    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    // Getters y setters para extension
    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    // Getters y setters para complemento
    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    // Getters y setters para telefono
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Getters y setters para idRol
    public Long getIdRol() {
        return idRol;
    }

    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }

    // Getters y setters para idSucursal
    public Long getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(Long idSucursal) {
        this.idSucursal = idSucursal;
    }

    // Getters y setters para usuario
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    // Getters y setters para status
    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    // Getters y setters para bloqueado
    public Boolean getBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(Boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    // Getters y setters para imagenBinaria
    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }
    // Getter para color
    public String getColor() {
        return color;
    }
    // Setter para color
    public void setColor(String color) {
        this.color = color;
    }
    

   


}
