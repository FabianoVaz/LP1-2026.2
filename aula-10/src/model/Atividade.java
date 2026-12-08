package model;

import java.util.ArrayList;
import java.util.List;

public class Atividade {
    private int id;
    private String nome;
    private int capacidade;

    private Evento evento;
    private List<Participante> participantes;
    
    public Atividade(){}
    public Atividade(String nome, int capacidade, Evento evento) {
        this.nome = nome;
        this.capacidade = capacidade;
        this.evento = evento;
        this.participantes = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "ID: " + id + "\tNome: " + nome + "\tVagas:" +capacidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public List<Participante> getParticipantes() {
        return participantes;
    }

    public void inscrever(Participante participante) {
        this.participantes.add(participante);
    }

    
}
