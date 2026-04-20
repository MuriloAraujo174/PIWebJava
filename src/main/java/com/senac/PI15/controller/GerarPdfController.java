package com.senac.PI15.controller;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;

import com.senac.PI15.data.ProdutoEntity;
import com.senac.PI15.data.UsuarioEntity;
import com.senac.PI15.data.FornecedorEntity;

import com.senac.PI15.service.ProdutoService;
import com.senac.PI15.service.UsuarioService;
import com.senac.PI15.service.FornecedorService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
public class GerarPdfController {
    
    @Autowired
    private ProdutoService produtoService;
    
    @Autowired
    private FornecedorService fornecedorService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    
    @GetMapping("/relatorio/pdf")
    public void geraPdf(HttpServletResponse response) throws IOException {
        
        response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=relatorio.pdf");

    PdfWriter writer = new PdfWriter(response.getOutputStream());
    PdfDocument pdf = new PdfDocument(writer);
    Document documento = new Document(pdf);

        documento.add(new Paragraph("Relatório de Produtos"));
        
        documento.add(new Paragraph("\nProdutos").setBold());
        
        List<ProdutoEntity> produtos = produtoService.ListaDeProdutos();
        
        Table tabelaProdutos = new Table(3);
        tabelaProdutos.addCell("Nome");
        tabelaProdutos.addCell("Quantidade");
        tabelaProdutos.addCell("Preço");
        
        for(ProdutoEntity p : produtos) {
            tabelaProdutos.addCell(p.getNome() != null ? p.getNome() : "");
            tabelaProdutos.addCell(String.valueOf(p.getQuantidade()));
            tabelaProdutos.addCell("R$ " + p.getValor());
            tabelaProdutos.addCell(p.getCategoria() != null ? p.getCategoria() : "");
        }
        
        documento.add(tabelaProdutos);
        
        documento.add(new Paragraph("\nFuncionarios").setBold());
        
        List<UsuarioEntity> usuarios = usuarioService.listarTodos();
        
        Table tabelaUsuarios = new Table(2);
        tabelaUsuarios.addCell("nome");
        tabelaUsuarios.addCell("email");
        
        for(UsuarioEntity u : usuarios) {
            tabelaUsuarios.addCell(u.getNome() != null ? u.getNome() : "");
            tabelaUsuarios.addCell(u.getEmail() != null ? u.getEmail() : "");
        }
        
        documento.add(tabelaUsuarios);
        
        documento.add(new Paragraph("\n Fornecedores").setBold());
        
        List<FornecedorEntity> fornecedores = fornecedorService.listaDeFornecedores();
        
        Table tabelaFornecedores = new Table(2);
        tabelaFornecedores.addCell("Nome");
        tabelaFornecedores.addCell("CNPJ");
        
        for(FornecedorEntity f : fornecedores) {
            tabelaFornecedores.addCell(f.getNome() != null ? f.getNome() : "");
            tabelaFornecedores.addCell(f.getCnpj() != null ? f.getCnpj() : "");
        }
        
        documento.add(tabelaFornecedores);
        
        documento.close();
        
    }
    
    
}
