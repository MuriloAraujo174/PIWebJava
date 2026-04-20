package com.senac.PI15.data;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepositorio extends JpaRepository<ProdutoEntity, Integer>  {
 
    ProdutoEntity findByNome(String nome);
    List<ProdutoEntity> findByCategoriaIgnoreCase(String categoria);
    List<ProdutoEntity> findByNomeStartingWith(String nome);
    List<ProdutoEntity> findByNomeEndingWith(String nome);
    List<ProdutoEntity> findByNomeContaining(String nome);
    List<ProdutoEntity> findByNomeContainingIgnoreCase(String nome);
    List<ProdutoEntity> findByOrderByNomeAsc();
    List<ProdutoEntity> findByOrderByNomeDesc();
    
}
