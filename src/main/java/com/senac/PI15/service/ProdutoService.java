package com.senac.PI15.service;

import com.senac.PI15.data.ProdutoEntity;
import com.senac.PI15.data.ProdutoRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoRepositorio produtoRepositorio;
    
    public ProdutoEntity cadastroProduto(ProdutoEntity produto) {
        return produtoRepositorio.save(produto);
    }
    
    public List<ProdutoEntity> ListaDeProdutos() {
        return produtoRepositorio.findAll();
    }
    
    public List<ProdutoEntity> buscarProdutoCategoria(String categoria) {
        return produtoRepositorio.findByCategoriaIgnoreCase(categoria);
    }
    
    public List<ProdutoEntity> buscarPorNome(String nome) {
        return produtoRepositorio.findByNomeContainingIgnoreCase(nome);
    }
    
}
