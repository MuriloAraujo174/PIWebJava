package com.senac.PI15.controller;

import com.senac.PI15.data.ProdutoEntity;
import com.senac.PI15.service.ProdutoService;
import jakarta.websocket.server.PathParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produto")
public class ProdutoController {
    
    @Autowired
    ProdutoService produtoService;
    
    @GetMapping("/lista")
    public List<ProdutoEntity> listar() {
        return produtoService.ListaDeProdutos();
    }
    
    @PostMapping("/produtos")
    public ProdutoEntity cadastraProduto(@RequestBody ProdutoEntity produto) {
        return produtoService.cadastroProduto(produto);
        
    }
    
    @GetMapping("/categoria/{categoria}")
    public List<ProdutoEntity> buscarPorCategoria(@PathVariable String categoria) {
        return produtoService.buscarProdutoCategoria(categoria);
    }
    
    @GetMapping("/buscar")
    public List<ProdutoEntity> buscarProduto(@RequestParam String nome) {
        return produtoService.buscarPorNome(nome);
    }
    
}
