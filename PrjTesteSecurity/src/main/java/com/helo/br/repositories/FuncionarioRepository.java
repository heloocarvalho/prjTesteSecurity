package com.helo.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.helo.br.entities.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{
	
	
}
