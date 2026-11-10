package model;

public class Funcionario extends Object {

    private int matricula;
    private String nome, cargo;
    private double salario;
    
    @Override
    public String toString() {
        return "Matricula:" + matricula + "\tNome: " + nome + "\tCargo: " + cargo;
    }

    public Funcionario(){
    }

    public Funcionario(int matricula, String nome, String cargo, double salario) {
        this.setMatricula(matricula);
        this.setCargo(cargo);
        this.setNome(nome);
        this.setSalario(salario);
    }

    public int getMatricula() {
        return matricula;
    }
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
}
