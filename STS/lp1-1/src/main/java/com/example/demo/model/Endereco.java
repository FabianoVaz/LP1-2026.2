package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity	
public class Endereco {

	@Id
	@GeneratedValue
	private int id;
	
	private String rua;
	private String bairro;
	private String cidade;
}
