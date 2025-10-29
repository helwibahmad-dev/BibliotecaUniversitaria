package br.app;
import br.model.*;
import br.repository.BibliotecaRepository;
import br.service.EmprestimoService;
import java.util.List;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {

        BibliotecaRepository repo = new BibliotecaRepository();
        EmprestimoService service = new EmprestimoService(repo);

        System.out.println("=== SISTEMA DE GERENCIAMENTO DE EMPRÉSTIMOS ===\n");

        Endereco endAluno = new Endereco("Rua 201", "373", "Setor Leste Vila Nova", "Goiânia", "74643-050");
        Editora editora = new Editora("Saraiva", "12.345.678/0001-99");
        Funcionario f = new Funcionario("Maykon", "F001", true);
        Aluno a = new Aluno("12345", "Helwi Bahmad", "ADS", "6299685-3255", "helwi@pucgo.edu.br", endAluno);
        Livro l = new Livro("Java para Iniciantes", "Deitel", 2020, "123456", "Programação", 3, editora);

        repo.getAlunos().add(a);
        repo.getLivros().add(l);

        System.out.println("[CADASTROS]");
        System.out.println("Aluno cadastrado: " + a.getNome() + " (RA: " + a.getRa() + ")");
        System.out.println("Livro cadastrado: " + l.getTitulo() + " - " + l.getAutor() + " (Categoria: " + l.getCategoria() + ")");
        System.out.println("Editora: " + editora.getNome());
        System.out.println("Funcionário responsável: " + f.getNome() + " (Supervisor: " + (f.isSupervisor() ? "sim" : "não") + ")");
        System.out.println("--------------------------------------------\n");

        System.out.println("[EMPRÉSTIMO]");
        service.realizarEmprestimo(a.getRa(), List.of(l), f);
        System.out.println("Livro \"" + l.getTitulo() + "\" emprestado com sucesso!");
        System.out.println("Data do empréstimo: " + LocalDate.now());
        System.out.println("Devolução prevista para: " + LocalDate.now().plusDays(7));
        System.out.println("Exemplares restantes: " + l.getExemplaresDisponiveis());
        System.out.println("--------------------------------------------\n");

        System.out.println("[DEVOLUÇÃO]");
        service.devolverLivro(a.getRa(), l);
        System.out.println("--------------------------------------------\n");

        System.out.println("[PILHA DE CONFERÊNCIA]");
        repo.getLivrosEmConferencia().forEach(lv -> System.out.println("- " + lv.getTitulo()));
        System.out.println("--------------------------------------------\n");

        System.out.println("[PROCESSO DE CONFERÊNCIA]");
        if (!repo.getLivrosEmConferencia().isEmpty()) {
            Livro conferido = repo.getLivrosEmConferencia().pop(); // retira da pilha
            conferido.setExemplaresDisponiveis(conferido.getExemplaresDisponiveis() + 1);
            System.out.println("Livro \"" + conferido.getTitulo() + "\" conferido e devolvido ao acervo.");
            System.out.println("Exemplares disponíveis atualizados: " + conferido.getExemplaresDisponiveis());
        }
        System.out.println("--------------------------------------------\n");

        System.out.println("[RESUMO FINAL]");
        System.out.println("Total de alunos cadastrados: " + repo.getAlunos().size());
        System.out.println("Total de livros cadastrados: " + repo.getLivros().size());
        System.out.println("Livros atualmente aguardando conferência: " + repo.getLivrosEmConferencia().size());
    }
}
