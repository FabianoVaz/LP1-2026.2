package com.example.demo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Funcionario;

@Repository
public interface FuncionarioRepo extends CrudRepository<Funcionario, Integer>{
	
}
