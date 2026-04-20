package com.senac.PI15.service;

import com.senac.PI15.data.FornecedorEntity;
import com.senac.PI15.data.FornecedorRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FornecedorService {
    
    @Autowired
    private FornecedorRepositorio fornecedorRepositorio;
    
    public FornecedorEntity cadastra(FornecedorEntity fornecedor) {
        return fornecedorRepositorio.save(fornecedor);
    }
    
    public List<FornecedorEntity> listaDeFornecedores() {
        return fornecedorRepositorio.findAll();
    }
    
    
}
