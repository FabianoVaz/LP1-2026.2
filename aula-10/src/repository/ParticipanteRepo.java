package repository;

import java.util.ArrayList;
import java.util.List;

import model.Atividade;
import model.Participante;

public class ParticipanteRepo {
    
    private static List<Participante> lista = new ArrayList<>();

    public void inserir(Participante p){
        p.setId(lista.size()+1);
        lista.add(p);
        System.out.println(p);
    }

    public void exibir(){
        for (Participante participante : lista) {
            System.out.println(participante);
        }
    }

    public Participante localizar(int id){
        for (Participante participante : lista) {
            if(participante.getId() == id)
                return participante;
        }
        return null;
    }
}
