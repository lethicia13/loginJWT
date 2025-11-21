package com.example.demo.repository;

import java.util.Optional;

import com.example.demo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LoginRepository extends JpaRepository<Usuario, Long>{

	public Optional<Usuario> findByUsername(String login);
	
}
