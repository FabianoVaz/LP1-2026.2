import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    static List<Atividade> atividades = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        // Aluno: nome, turma, nota (int)
        Scanner scanner = new Scanner(System.in);
        for(int i=1; i<4; i++){
            //System.out.println("ID: ");         int id = scanner.nextInt();
            System.out.println("Título: ");     String t = scanner.next();
            System.out.println("Descrição: ");  String d = scanner.next();
            System.out.println("Responsável: ");String r = scanner.next();
            System.out.println("Tipo: ");       int tp = scanner.nextInt();

            Atividade a = new Atividade(i, t, d, r, tp);
            inserir(a);
        }

        remover(2);

        Atividade retornada = localizarById(3);
        System.out.println( retornada.titulo );

        imprimir();
    }

    public static void inserir(Atividade atividade){
        atividades.add(atividade);
    }

    public static void remover(int id){
        for(Atividade a : atividades){
            if(a.id == id){
                atividades.remove(a);
                return;
            }
        }
    }

    public static Atividade localizarById(int id){
        for(Atividade a : atividades){
            if(a.id == id){
                return a;
            }
        }
        return null;
    }

    public static void imprimir(){
        for( Atividade a : atividades){
            System.out.println("ID: " + a.id);
            System.out.println("Tipo: " + a.tipo);
            System.out.println("Descricao: " + a.descricao);
            System.out.println("Título: " + a.titulo);
            System.out.println("Responsável: " + a.responsavel);
        }
    }
}   
class Atividade{
    int id, tipo;
    String titulo, descricao, responsavel;

    public Atividade(int id, String titulo, String descricao, String responsavel, int tipo) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.tipo = tipo;
    }
    public Atividade(){}
}