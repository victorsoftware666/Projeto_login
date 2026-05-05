package com.projetologin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.projetologin.entity.ProdutoEntity;
import com.projetologin.service.ProdutoService;

@RestController
@RequestMapping("/produtos")

public class ProdutoController {
	
	@Autowired
    private ProdutoService service;

    @PostMapping
    public ProdutoEntity salvar(@RequestBody ProdutoEntity produto) {
        return service.salvar(produto);
    }

    @GetMapping
    public List<ProdutoEntity> listar() {
        return service.listar();

}
    
}
