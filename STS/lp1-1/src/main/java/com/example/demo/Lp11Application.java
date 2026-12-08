package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.model.Departamento;
import com.example.demo.model.Funcionario;
import com.example.demo.repository.DepartamentoRepo;
import com.example.demo.repository.FuncionarioRepo;

@SpringBootApplication
public class Lp11Application {

	@Autowired
	private static FuncionarioRepo repoFunc;
	
	@Autowired
	private static DepartamentoRepo repoDepto;
	
	public static void main(String[] args) {
		SpringApplication.run(Lp11Application.class, args);
		
		Funcionario f = new Funcionario();
		f.setNomeCompleto("Nome");
		repoFunc.save(f);
		repoFunc.findById(1);
		repoFunc.findAll();
		repoFunc.deleteById(1);
		repoFunc.delete(f);

		Departamento d = new Departamento();
		repoDepto.save(d);
		repoDepto.findById(1);
		repoDepto.findAll();
		repoDepto.deleteById(1);
		repoDepto.delete(d);
	}

}







