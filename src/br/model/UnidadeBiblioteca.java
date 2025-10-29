package br.model;

public class UnidadeBiblioteca {
    private String nomeUnidade;
    private String cnpj;
    private Endereco endereco;
    private String responsavelLocal;

    public UnidadeBiblioteca(String nomeUnidade, String cnpj, Endereco endereco, String responsavelLocal) {
        this.nomeUnidade = nomeUnidade;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.responsavelLocal = responsavelLocal;
    }

    public String getNomeUnidade() {
        return nomeUnidade;
    }

    public void setNomeUnidade(String nomeUnidade) {
        this.nomeUnidade = nomeUnidade;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public String getResponsavelLocal() {
        return responsavelLocal;
    }

    public void setResponsavelLocal(String responsavelLocal) {
        this.responsavelLocal = responsavelLocal;
    }
}
