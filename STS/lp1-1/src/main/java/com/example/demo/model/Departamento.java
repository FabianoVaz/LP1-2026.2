package com.example.demo.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity	
public class Departamento {

	@Id
	@GeneratedValue
	private int id;
	
	private String nome;
	private String setor;
	
	@OneToMany
	private List<Funcionario> funcionarios;
	
	@ManyToMany
	private List<Funcionario> responsaveis;
}











