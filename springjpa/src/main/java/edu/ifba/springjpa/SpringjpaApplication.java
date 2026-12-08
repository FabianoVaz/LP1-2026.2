package edu.ifba.springjpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringjpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringjpaApplication.class, args);
	}


	// User -> UI ->
    // API: GET localhost:8080/aluno (nome, cpf, turma, disciplina)
    // 1. Controller: Validação de entrada
    // 2. Service: Regra de Negócio (CPF duplicado)
    // 3. Repository: CRUD/JPA
    // 4. Model: Entidades/Objeto/Classes Básica

    // RestAPI
    // Metódos HTTP: GET POST DELETE PUT/PATCH
    // POST:    INSERT | Cadastrar
    // DELETE:  DELETE | Remover
    // PUT:     UPDATE | Editar (objeto)
    // PATCH:   UPDATE | Editar (parte de um objeto)
    // GET:     SELECT | Listar (todos), Filtrar (alguns), Localizar (um)
}
