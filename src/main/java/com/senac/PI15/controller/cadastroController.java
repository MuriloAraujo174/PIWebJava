package com.senac.PI15.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senac.PI15.data.UsuarioEntity;
import com.senac.PI15.service.UsuarioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/usuario")
public class cadastroController {
    
    @Autowired
    UsuarioService usuarioService;
    
    @GetMapping("/lista") 
    public List<UsuarioEntity> listaFuncionario() {
        return usuarioService.listarTodos();
    }
    
    @PostMapping("/salvar")
    public UsuarioEntity salvarUsuario(@RequestBody UsuarioEntity usuario) {
        
        return usuarioService.salvarUsuario(usuario);
        
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioEntity usuario) {
        
        UsuarioEntity usuarioLogado = usuarioService.login(
                usuario.getEmail(),
                usuario.getSenha());
        
        if(usuarioLogado != null) {
            return ResponseEntity.ok(usuarioLogado);
        } else {
            return ResponseEntity.status(401).body("Email ou senha invalidos verifique os campos");
        }
        
    }
    
}
