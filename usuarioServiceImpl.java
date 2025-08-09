package com.registro.registro.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.registro.registro.dto.usuarioRequestDto;
import com.registro.registro.model.usuario;
import com.registro.registro.repository.usuarioRepository;
import com.registro.registro.service.emailService;
import com.registro.registro.service.qrCodeService;
import com.registro.registro.service.usuarioService;

@Service
public class usuarioServiceImpl implements usuarioService {
    @Autowired
    private usuarioRepository usuariorepository;
    @Autowired
    private emailService email;
    @Autowired
    private qrCodeService qrCode;
    
    @Override
    public boolean createusuario(usuarioRequestDto request) {
        try {
            usuario usuarioN =new usuario();
            usuarioN.setNombre(request.getNombre());
            usuarioN.setPrimerApellido(request.getPrimerApellido());
            usuarioN.setSegunddoApellido(request.getSegundoApellido());
            usuarioN.setCorreo(request.getCorreo());
            usuariorepository.save(usuarioN);
            email.sendEmailQr(request.getCorreo(), "Registro",request.getNombre(), qrCode.generateQRCode("https://www.facebook.com/", 300, 300));
            qrCode.generateQRCode(request.getNombre(), 300, 300);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
    
        }
    }

    public boolean deleteUser(Long idUsuario){
        try {
            usuariorepository.deleteById(idUsuario);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
}
