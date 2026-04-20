package com.senac.PI15.controller;

import com.senac.PI15.data.ProdutoEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginasController {
    
    
    @GetMapping("/index")
    public String mostraIndex() {
        
        return "index";
    }
    
    @GetMapping("/cadastroProduto")
    public String mostraCadastroProduto() {
        return "cadastroProduto";
    }
    
    @GetMapping("/login") 
    public String mostraLogin() {
        
        return "login";
    }
    
    @GetMapping("/cadastro")
    public String mostraCadastro() {
        return "cadastro";
    }
    
    @GetMapping("/usuario")
    public String mostraUsuario() {
        return "usuario";
    }
    
    @GetMapping("/cadastroFuncionario")
    public String mostraFuncionarioCadastro() {
        return "cadastroFuncionario";
    }
    
    @GetMapping("/gerenciamentoFuncionario")
    public String MostraGerenciamentoFuncionario() {
        return "gerenciamentoFuncionario";
    }
    
    @GetMapping("/cadastroFornecedor")
    public String mostraFornecedor() {
        return "cadastroFornecedor";
    }
    
    @GetMapping("/categoria")
    public String mostraCategoria() {
        return "categoria";
    }
    
    @GetMapping("/estoque")
    public String mostraEstoque() {
        return "estoque";
    }
    
    @GetMapping("/relatorio")
    public String mostraRelatorio() {
        return "relatorio";
    }
    
}
