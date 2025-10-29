package br.service;

import br.model.Aluno;
import br.model.Emprestimo;
import br.model.Funcionario;
import br.model.Livro;
import br.repository.BibliotecaRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoService {
    private BibliotecaRepository repo;

    public EmprestimoService(BibliotecaRepository repo) {
        this.repo = repo;
    }

    public void realizarEmprestimo(String ra, List<Livro> livros, Funcionario func) {
        Aluno aluno = repo.getAlunos()
                .stream()
                .filter(a -> a.getRa().equals(ra))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado!"));

        Emprestimo emp = new Emprestimo();
        emp.setAluno(aluno);
        emp.setLivros(livros);
        emp.setDataEmprestimo(LocalDate.now());
        emp.setDataPrevistaDevolucao(LocalDate.now().plusDays(7));
        emp.setFuncionarioResponsavel(func);

        repo.getEmprestimosAtivos().computeIfAbsent(ra, k -> new ArrayList<>()).add(emp);

        // Atualiza exemplares
        livros.forEach(l -> l.setExemplaresDisponiveis(l.getExemplaresDisponiveis() - 1));
    }

    public void devolverLivro(String ra, Livro livro) {
        repo.getLivrosEmConferencia().push(livro);
        System.out.println("Livro devolvido e aguardando conferência: " + livro.getTitulo());
    }
}
