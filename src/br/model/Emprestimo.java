package br.model;

import java.time.LocalDate;
import java.util.List;

public class Emprestimo {
    private Aluno aluno;
    private List<Livro> livros;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private Funcionario funcionarioResponsavel;
    private boolean aprovadoSupervisor; // se houve autorização especial

    public Emprestimo(Aluno aluno, List<Livro> livros, LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao, Funcionario funcionarioResponsavel, boolean aprovadoSupervisor) {
        this.aluno = aluno;
        this.livros = livros;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.funcionarioResponsavel = funcionarioResponsavel;
        this.aprovadoSupervisor = aprovadoSupervisor;
    }

    public Emprestimo() {

    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public Funcionario getFuncionarioResponsavel() {
        return funcionarioResponsavel;
    }

    public void setFuncionarioResponsavel(Funcionario funcionarioResponsavel) {
        this.funcionarioResponsavel = funcionarioResponsavel;
    }

    public boolean isAprovadoSupervisor() {
        return aprovadoSupervisor;
    }

    public void setAprovadoSupervisor(boolean aprovadoSupervisor) {
        this.aprovadoSupervisor = aprovadoSupervisor;
    }
}

