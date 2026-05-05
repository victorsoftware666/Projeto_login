package com.projetologin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.projetologin.repository.LoginRepository;

public class LoginService {
	
	 @Autowired
	    private LoginRepository repository;

	    public Login salvar(Login login) {
	        return repository.save(login);
	    }

	    public List<LoginService> listar() {
	        return repository.findAll();

}
	    
}


