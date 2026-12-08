package repository;

import java.util.ArrayList;
import java.util.List;

import model.Funcionario;

public class RepoFuncionarios {
    
    final List<Funcionario> lista = new ArrayList<>();

    // INSERT
    public void inserir(Funcionario funcionario){
        lista.add(funcionario);
    }

    // DELETE
    public void excluirByMatricula(int matricula){
       lista.remove(localizarFuncionarioByMatricula(matricula)); 
    }

    // UPDATE
    public void editar(Funcionario funcionarioNovo){
        
    }

    // SELECT
    public Funcionario localizarFuncionarioByMatricula(int matricula){
        for (Funcionario funcionario : lista) {
            if( funcionario.getMatricula() == matricula ){
                return funcionario;
            }
        }
        return null;
    }

    // SELECT
    public List<Funcionario> listar(){
        return lista;
    }

    public void exibir(){
        for (Funcionario funcionario : lista) {
            System.out.println(funcionario);
        }
    }
}
