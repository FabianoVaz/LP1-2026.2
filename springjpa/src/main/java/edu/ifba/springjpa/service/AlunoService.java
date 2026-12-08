package edu.ifba.springjpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ifba.springjpa.model.Aluno;
import edu.ifba.springjpa.repository.AlunoRepo;

@Service 
public class AlunoService {

    // Regra de Negócio -> Repository
    @Autowired 
    private AlunoRepo repo;

    public void cadastrar(Aluno a){
        // Regra de Negócio -> OK
        repo.save(a);
    }

    public List<Aluno> listar(){
        return repo.findAll();
    }
}
