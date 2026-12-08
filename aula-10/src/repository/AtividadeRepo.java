package repository;

import java.util.ArrayList;
import java.util.List;

import model.Atividade;
import model.Participante;

public class AtividadeRepo {
    
    private static List<Atividade> lista = new ArrayList<>();

    public void inserir(Atividade p){
        p.setId(lista.size()+1);
        lista.add(p);
        System.out.println(p);
    }

    public void exibir(){
        for (Atividade atividade : lista) {
            System.out.println(atividade);
        }
    }

    public Atividade localizar(int id){
        for (Atividade atividade : lista) {
            if(atividade.getId() == id)
                return atividade;
        }
        return null;
    }

    public void inscrever(Participante p, Atividade a){
        a.inscrever(p);
    }

    public void exibirParticipantes(Atividade a){
        for (Participante participante : a.getParticipantes()) {
            System.out.println(participante);
        }
    }
}
