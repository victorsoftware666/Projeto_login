package com.projetologin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.projetologin.entity.LoginEntity;
import com.projetologin.service.LoginService;

@RestController
@RequestMapping("/login") 

public class LoginController {
	
	 @Autowired
	    private LoginService service;

	    @PostMapping
	    public Login salvar(@RequestBody Login login) {
	        return service.salvar(login);
	    }

	    @GetMapping
	    public List<Login> listar() {
	        return service.listar();

}
	    
}
