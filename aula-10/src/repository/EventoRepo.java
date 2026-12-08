package repository;

import java.util.ArrayList;
import java.util.List;

import model.Evento;

public class EventoRepo {
    
    private static List<Evento> lista = new ArrayList<>();

    public void inserir(Evento p){
        p.setId(lista.size()+1);
        lista.add(p);
        System.out.println(p);
    }

    public void exibir(){
        for (Evento evento : lista) {
            System.out.println(evento);
        }
    }

    public Evento localizar(int id){
        for (Evento evento : lista) {
            if(evento.getId() == id)
                return evento;
        }
        return null;
    }
}
