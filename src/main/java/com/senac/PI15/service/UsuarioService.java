package com.senac.PI15.service;

import com.senac.PI15.data.UsuarioEntity;
import com.senac.PI15.data.UsuarioRepositorio;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;
    
    public List<UsuarioEntity> listarTodos() {
        return usuarioRepositorio.findAll();
    }
    
    public UsuarioEntity salvarUsuario(UsuarioEntity usuario) {
        return usuarioRepositorio.save(usuario);
    }
    
    public UsuarioEntity login(String email, String senha) {
        UsuarioEntity usuario = usuarioRepositorio.findByEmail(email);
        
        if(usuario != null && usuario.getSenha().equals(senha)) {
            return usuario;
        }
        return null;
    }
    
}
