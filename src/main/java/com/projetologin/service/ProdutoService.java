package com.projetologin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.projetologin.entity.ProdutoEntity;
import com.projetologin.repository.ProdutoRepository;

@Service

public class ProdutoService {
	
	@Autowired
    private ProdutoRepository repository;

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();

}
    
}
