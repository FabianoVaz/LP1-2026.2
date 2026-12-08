package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity						// Create Table
public class Funcionario {

	@Id						// Primary-Key
	@GeneratedValue			// Auto-inc
	private int matricula;
	
	private String nomeCompleto;
	private String email;
	
	@ManyToOne				// Foreign-Key
	private Departamento dpto;
	
	@OneToOne				// Foreign-Key
	private Endereco endereco;
}

















