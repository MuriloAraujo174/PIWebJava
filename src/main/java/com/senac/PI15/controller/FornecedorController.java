package com.senac.PI15.controller;

import com.senac.PI15.data.FornecedorEntity;
import com.senac.PI15.service.FornecedorService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/fornecedor")
public class FornecedorController {
    
    @Autowired
    private FornecedorService fornecedorService;
    
    @PostMapping
    public FornecedorEntity cadastro(@RequestBody FornecedorEntity fornecedor) {
        return fornecedorService.cadastra(fornecedor);
    }
    
    @GetMapping
    public List<FornecedorEntity> listaFornecedor() {
        return fornecedorService.listaDeFornecedores();
    }
    
}
