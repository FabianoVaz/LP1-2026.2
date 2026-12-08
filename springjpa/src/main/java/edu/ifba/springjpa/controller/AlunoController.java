package edu.ifba.springjpa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.ifba.springjpa.model.Aluno;
import edu.ifba.springjpa.repository.AlunoRepo;
import edu.ifba.springjpa.service.AlunoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("aluno") 
public class AlunoController {
    
    // Validação da entrada -> Service
    @Autowired
    private AlunoService service;

    @GetMapping("add") // GET localhost:8080/aluno/add
    public void cadastrar(Aluno a){
        a.setNome("João");
        a.setEmail("joao@email.com");
        
        service.cadastrar(a);
    }

    @GetMapping("listar") // GET localhost:8080/aluno/listar
    public List<Aluno> listar(){
        return service.listar();
    }
}
