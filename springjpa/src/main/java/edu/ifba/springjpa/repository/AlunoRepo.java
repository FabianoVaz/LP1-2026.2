package edu.ifba.springjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.ifba.springjpa.model.Aluno;

@Repository
public interface AlunoRepo extends JpaRepository<Aluno, Integer> {
    
}
