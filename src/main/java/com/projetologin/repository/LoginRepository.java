package com.projetologin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projetologin.entity.LoginEntity;

public interface LoginRepository extends JpaRepository<LoginRepository, Long> {

}
