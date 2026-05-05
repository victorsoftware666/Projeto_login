package com.projetologin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projetologin.entity.ProdutoEntity;

public interface ProdutoRepository extends JpaRepository<ProdutoRepository, Long> {
	

}
