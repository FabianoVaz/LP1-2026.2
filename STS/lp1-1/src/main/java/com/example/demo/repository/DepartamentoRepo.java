package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Departamento;

@Repository
public interface DepartamentoRepo extends JpaRepository<Departamento, Integer> {

}
