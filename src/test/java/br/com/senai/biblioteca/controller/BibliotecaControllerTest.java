package br.com.senai.biblioteca.controller;

import br.com.senai.biblioteca.model.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes Unitários - Controlador da Biblioteca")
class BibliotecaControllerTest {

    private BibliotecaController controller;

    @BeforeEach
    void setUp() {
        // Inicializa o controller limpo antes de cada teste
        controller = new BibliotecaController();
    }

    @Test
    @DisplayName("Deve retornar mensagem de sucesso ao realizar um empréstimo válido")
    void deveRetornarSucessoNoEmprestimo() {
        String resposta = controller.processarEmprestimo(
                "O Hobbit", "J.R.R. Tolkien", "123-456", 1937, "Usuario01", 7);

        assertEquals("Empréstimo realizado com sucesso", resposta, "A mensagem de sucesso deve estar exata");
        assertEquals(1, controller.getService().getEmprestimosAtivos().size(), "O serviço deve registrar 1 empréstimo ativo");
    }

    @Test
    @DisplayName("Deve retornar mensagem de falha ao tentar alugar um livro já emprestado")
    void deveRetornarFalhaNoEmprestimo() {
        // Realiza o primeiro empréstimo (vai dar certo)
        controller.processarEmprestimo(
                "O Hobbit", "J.R.R. Tolkien", "123-456", 1937, "Usuario01", 7);

        // Tenta realizar um segundo empréstimo do MESMO livro (mesmo ISBN)
        String respostaFalha = controller.processarEmprestimo(
                "O Hobbit", "J.R.R. Tolkien", "123-456", 1937, "Usuario02", 7);

        assertEquals("Falha ao realizar empréstimo", respostaFalha, "A mensagem de falha deve ser retornada para livros indisponíveis");
    }

    @Test
    @DisplayName("Deve formatar o relatório da biblioteca com as quantidades corretas")
    void deveGerarRelatorioCorretamente() {
        // 1. Adiciona um livro clássico (1937) e já faz o empréstimo dele
        controller.processarEmprestimo("O Hobbit", "Tolkien", "111", 1937, "User1", 5);

        // 2. Adiciona um livro não-clássico (2008) direto no acervo (sem emprestar)
        Livro livroModerno = new Livro("Clean Code", "Robert C. Martin", "222", 2008);
        controller.getService().adicionarLivro(livroModerno);

        // Gera o relatório
        String relatorio = controller.gerarRelatorioBiblioteca();

        // Verificação: Esperamos 2 livros no total, 1 empréstimo ativo e 1 clássico
        String relatorioEsperado = "Relatório: 2 livros, 1 empréstimos ativos, 1 clássicos";
        assertEquals(relatorioEsperado, relatorio, "A string do relatório deve estar formatada com as contagens exatas");
    }
}