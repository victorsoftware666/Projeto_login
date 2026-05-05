package com.projetologin.entity;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data

public class LoginEntity {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nome;
	    private String username;
	    private String password;

}
