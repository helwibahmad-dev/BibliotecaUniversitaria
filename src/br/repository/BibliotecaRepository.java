package br.repository;

import br.model.*;

import java.util.*;

public class BibliotecaRepository {

    private List<Aluno> alunos = new ArrayList<>();
    private List<Livro> livros = new LinkedList<>();

    private List<Editora> editoras = new ArrayList<>();
    private List<UnidadeBiblioteca> unidades = new ArrayList<>();

    private Set<String> categorias = new HashSet<>();

    private Map<String, List<Emprestimo>> emprestimosAtivos = new HashMap<>();

    private Stack<Livro> livrosEmConferencia = new Stack<>();

    private Queue<Aluno> filaAtendimento = new LinkedList<>();

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public List<Editora> getEditoras() {
        return editoras;
    }

    public List<UnidadeBiblioteca> getUnidades() {
        return unidades;
    }

    public Set<String> getCategorias() {
        return categorias;
    }

    public Map<String, List<Emprestimo>> getEmprestimosAtivos() {
        return emprestimosAtivos;
    }

    public Stack<Livro> getLivrosEmConferencia() {
        return livrosEmConferencia;
    }

    public Queue<Aluno> getFilaAtendimento() {
        return filaAtendimento;
    }
}

