package com.example.optos.dto;

public class ResponseUDto {
    private String usuario;
    private String contrasenia;
    private Boolean activo;
    private Long idUsuario;
    private ResponseDto responseDto;

    // Constructor
    public ResponseUDto(String usuario, String conttrasenia,Boolean activo,Long idUsuario, ResponseDto responseDto) {
        this.usuario = usuario;
        this.contrasenia = conttrasenia;
        this.activo=activo;
        this.idUsuario=idUsuario;
        this.responseDto = responseDto;
    }

    // Getters y setters
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public ResponseDto getResponseDto() {
        return responseDto;
    }

    public void setResponseDto(ResponseDto responseDto) {
        this.responseDto = responseDto;
    }
    
}
