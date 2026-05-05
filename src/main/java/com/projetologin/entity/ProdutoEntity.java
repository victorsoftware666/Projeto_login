package com.projetologin.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class ProdutoEntity {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nome;
	    private String descricao;
	    private Double preco;
	    private String url;
	}


