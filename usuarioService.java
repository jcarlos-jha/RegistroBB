package com.registro.registro.service;

import com.registro.registro.dto.usuarioRequestDto;

public interface usuarioService {
    boolean createusuario (usuarioRequestDto usuario);

    boolean deleteUser (Long idUsuario);
}
