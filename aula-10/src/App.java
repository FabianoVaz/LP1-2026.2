import java.util.Scanner;

import model.Atividade;
import model.Evento;
import model.Participante;
import repository.AtividadeRepo;
import repository.EventoRepo;
import repository.ParticipanteRepo;

public class App {
    static Scanner sc = new Scanner(System.in);
    
    static EventoRepo repoEvento = new EventoRepo();
    static ParticipanteRepo repoPart = new ParticipanteRepo();
    static AtividadeRepo repoAtiv = new AtividadeRepo();

    public static void main(String[] args) throws Exception {
        int op = 1 ;
        do {
            menu();
            op = sc.nextInt();
            switch (op) {
                case 0: System.exit(0);             break;
                case 1: addEvento();                break;
                case 2: addParticipante();          break;
                case 3: addAtividade();             break;
                case 4: inscreverParticipante();    break;
                case 5: exibirParticipantes();      break;
                default: System.out.println("Opção inválida!!");    break;
            }
        }while(op != 0);

        sc.close();
    }

    public static void menu(){
        System.out.println("1-Cadastrar Evento");
        System.out.println("2-Cadastrar Participante");
        System.out.println("3-Cadastrar Atividade");
        System.out.println("4-Inscrever");
        System.out.println("5-Listar participantes");
        System.out.print("Opção: ");
    }

    public static void addEvento(){
        System.out.print("Nome: ");
        String nome = sc.next();

        System.out.print("Local: ");
        String local = sc.next();

        System.out.print("Capacidade: ");
        int capacidade = sc.nextInt();

        Evento evento = new Evento(nome, local, capacidade);
        repoEvento.inserir(evento);
    }

    public static void addParticipante(){
        System.out.print("Nome: ");
        String nome = sc.next();
        
        System.out.print("Email: ");
        String email = sc.next();
        
        Participante participante = new Participante(nome, email);
        
        repoPart.inserir(participante);
    }
    
    public static void addAtividade(){
        System.out.print("Nome: ");
        String nome = sc.next();
        System.out.print("Capacidade: ");
        int capacidade = sc.nextInt();
        System.out.print("ID Evento: ");
        int idEvento = sc.nextInt();
        
        Evento evento = repoEvento.localizar(idEvento);
        
        Atividade atividade = new Atividade(nome, capacidade, evento);
        repoAtiv.inserir(atividade);
    }
    
    public static void inscreverParticipante(){
        System.out.print("ID Participante: ");
        int idParticipante = sc.nextInt();
        System.out.print("ID Atividade: ");
        int idAtividade = sc.nextInt();
        
        Participante participante = repoPart.localizar(idParticipante);
        Atividade atividade = repoAtiv.localizar(idAtividade);
        
        repoAtiv.inscrever(participante, atividade);
    }
    
    public static void exibirParticipantes(){
        System.out.print("ID Atividade: ");
        int idAtividade = sc.nextInt();

        Atividade atividade = repoAtiv.localizar(idAtividade);
        repoAtiv.exibirParticipantes(atividade);
    }
}
