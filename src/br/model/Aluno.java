package br.model;

public class Aluno {
    private String ra;
    private String nome;
    private String curso;
    private String telefone;
    private String emailInstitucional;
    private Endereco endereco;

    public Aluno(String ra, String nome, String curso, String telefone, String emailInstitucional, Endereco endereco) {
        this.ra = ra;
        this.nome = nome;
        this.curso = curso;
        this.telefone = telefone;
        this.emailInstitucional = emailInstitucional;
        this.endereco = endereco;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmailInstitucional() {
        return emailInstitucional;
    }

    public void setEmailInstitucional(String emailInstitucional) {
        this.emailInstitucional = emailInstitucional;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}

