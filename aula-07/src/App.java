import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Funcionario;
import repository.RepoFuncionarios;

/**
 * Funcionario: matricula, nome, cargo e salário
 * Menu: sair | add e listar
 * Lista: média
 */

public class App {

    static RepoFuncionarios repo = new RepoFuncionarios();

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        int opcao;
        while(true){
            menu();
            opcao = scanner.nextInt();
            switch(opcao){
                case 0:
                    System.out.println("Sair");
                    return;
                case 1:
                    // Obter dados
                    int matricula = repo.listar().size() + 1;
                    System.out.print("Nome: ");
                    String nome = scanner.next();
                    System.out.print("Cargo: ");
                    String cargo = scanner.next();
                    System.out.print("Salario: ");
                    double salario = scanner.nextDouble();

                    // Construir o objeto
                    Funcionario funcionario = new Funcionario(matricula, nome, cargo, salario);

                    // Manipular o objeto (INSERT)
                    repo.inserir(funcionario);
                    break;
                case 2:
                    repo.exibir();
                    break;
                case 3:
                    System.out.print("Matricula: ");
                    int mat = scanner.nextInt();

                    repo.excluirByMatricula(mat);
                    break;
                default:
                    System.out.println("Opção Inválida!!");
                    break;
            }
        }
    }

    public static void menu(){
        System.out.println("\n======= Menu =======");
        System.out.println("0 - Sair ");
        System.out.println("1 - Adicionar ");
        System.out.println("2 - Listar ");
        System.out.println("3 - Excluir ");
        System.out.println("==================");
        System.out.print("Opção: ");
    }
}
