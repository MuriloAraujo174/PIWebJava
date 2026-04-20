package com.senac.PI15.data;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository; 


public interface UsuarioRepositorio extends JpaRepository<UsuarioEntity, Integer> {
    UsuarioEntity findByNome(String nome);
    UsuarioEntity findByEmail(String email);
    List<UsuarioEntity> findByNomeStartingWith(String nome);
    List<UsuarioEntity> findByNomeEndingWith(String nome);
    List<UsuarioEntity> findByNomeContaining(String nome);
    List<UsuarioEntity> findByOrderByNomeAsc();
    List<UsuarioEntity> findByOrderByNomeDesc();
}
