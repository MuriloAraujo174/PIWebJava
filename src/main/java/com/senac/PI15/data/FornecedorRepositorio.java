package com.senac.PI15.data;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepositorio extends JpaRepository<FornecedorEntity, Integer>{
    
    FornecedorEntity findByNome(String nome);
    List<FornecedorEntity> findByNomeStartingWith(String nome);
    List<FornecedorEntity> findByNomeEndingWith(String nome);
    List<FornecedorEntity> findByNomeContaining(String nome);
    List<FornecedorEntity> findByOrderByNomeAsc();
    List<FornecedorEntity> findByOrderByNomeDesc();
    
}
