package br.model;

public class Funcionario {
    private String nome;
    private String matricula;
    private boolean supervisor; // se for bibliotecário supervisor

    public Funcionario(String nome, String matricula, boolean supervisor) {
        this.nome = nome;
        this.matricula = matricula;
        this.supervisor = supervisor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public boolean isSupervisor() {
        return supervisor;
    }

    public void setSupervisor(boolean supervisor) {
        this.supervisor = supervisor;
    }
}

