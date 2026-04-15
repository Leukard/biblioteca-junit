package br.com.senai.biblioteca.service;

import br.com.senai.biblioteca.model.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes Unitários - Serviço de Biblioteca")
class BibliotecaServiceTest {

    private BibliotecaService bibliotecaService;
    private Livro livro1;
    private Livro livro2;

    @BeforeEach
    void setUp() {
        bibliotecaService = new BibliotecaService();
        livro1 = new Livro("Clean Code", "Robert C. Martin", "111", 2008);
        livro2 = new Livro("O Mítico Homem-Mês", "Frederick Brooks", "222", 1975); // Clássico!
    }

    @Nested
    @DisplayName("Gerenciamento do Acervo")
    class AcervoTests {

        @Test
        @DisplayName("Deve adicionar um livro não nulo e não duplicado ao acervo")
        void deveAdicionarLivroValido() {
            bibliotecaService.adicionarLivro(livro1);

            assertEquals(1, bibliotecaService.getAcervo().size(), "O acervo deve ter 1 livro");
            assertTrue(bibliotecaService.getAcervo().contains(livro1));
        }

        @Test
        @DisplayName("Não deve adicionar livros nulos ou duplicados")
        void naoDeveAdicionarLivroNuloOuDuplicado() {
            bibliotecaService.adicionarLivro(livro1);
            bibliotecaService.adicionarLivro(livro1); // Tentativa de duplicata
            bibliotecaService.adicionarLivro(null);   // Tentativa de nulo

            assertEquals(1, bibliotecaService.getAcervo().size(), "O acervo deve ignorar nulos e duplicatas");
        }

        @Test
        @DisplayName("Deve buscar livros por título ignorando maiúsculas e minúsculas")
        void deveBuscarPorTituloCaseInsensitive() {
            bibliotecaService.adicionarLivro(livro1);

            List<Livro> resultado = bibliotecaService.buscarPorTitulo("clean");

            assertEquals(1, resultado.size());
            assertEquals("Clean Code", resultado.get(0).getTitulo());
        }

        @Test
        @DisplayName("Deve contar corretamente a quantidade de livros clássicos")
        void deveContarLivrosClassicos() {
            bibliotecaService.adicionarLivro(livro1); // Não clássico (2008)
            bibliotecaService.adicionarLivro(livro2); // Clássico (1975)

            int qtdClassicos = bibliotecaService.contarLivrosClassicos();

            assertEquals(1, qtdClassicos, "Deve encontrar apenas 1 livro clássico no acervo");
        }
    }

    @Nested
    @DisplayName("Regras de Empréstimo")
    class EmprestimoTests {

        @Test
        @DisplayName("Deve realizar empréstimo de um livro disponível")
        void deveRealizarEmprestimoComSucesso() {
            boolean sucesso = bibliotecaService.realizarEmprestimo(livro1, "User123", 10);

            assertTrue(sucesso, "O empréstimo deve ser realizado com sucesso");
            assertEquals(1, bibliotecaService.getEmprestimosAtivos().size(), "Deve haver 1 empréstimo ativo");
            assertFalse(bibliotecaService.isLivroDisponivel(livro1), "O livro não deve mais estar disponível");
        }

        @Test
        @DisplayName("Não deve realizar empréstimo se o livro já estiver alugado")
        void naoDeveEmprestarLivroIndisponivel() {
            bibliotecaService.realizarEmprestimo(livro1, "User123", 10); // Primeiro aluguel

            boolean sucessoSegundoAluguel = bibliotecaService.realizarEmprestimo(livro1, "User456", 10);

            assertFalse(sucessoSegundoAluguel, "Não deve permitir um segundo empréstimo do mesmo livro");
            assertEquals(1, bibliotecaService.getTodosEmprestimos().size());
        }
    }

    @Nested
    @DisplayName("Regras de Devolução e Multa")
    class DevolucaoTests {

        @Test
        @DisplayName("Deve realizar devolução no prazo sem cobrar multa")
        void deveDevolverSemMulta() {
            // Empresta hoje com prazo de 10 dias
            bibliotecaService.realizarEmprestimo(livro1, "User123", 10);

            // Devolve hoje mesmo
            double multa = bibliotecaService.realizarDevolucao(livro1, "User123", LocalDate.now());

            assertEquals(0.0, multa, "A multa deve ser 0 para devoluções no prazo");
            assertTrue(bibliotecaService.isLivroDisponivel(livro1), "O livro deve voltar a ficar disponível");
            assertEquals(0, bibliotecaService.getEmprestimosAtivos().size(), "Não deve haver empréstimos ativos");
        }

        @Test
        @DisplayName("Deve calcular multa corretamente ao devolver com atraso")
        void deveDevolverComMulta() {
            // Empresta hoje com prazo de 10 dias
            bibliotecaService.realizarEmprestimo(livro1, "User123", 10);

            // Simula devolução 15 dias no futuro (5 dias de atraso)
            LocalDate dataAtrasada = LocalDate.now().plusDays(15);
            double multa = bibliotecaService.realizarDevolucao(livro1, "User123", dataAtrasada);

            // 5 dias de atraso * R$ 2,00 (regra que consertamos antes) = 10.0
            assertEquals(10.0, multa, "Deve cobrar R$ 10,00 por 5 dias de atraso");
        }

        @Test
        @DisplayName("Deve retornar -1 ao tentar devolver um empréstimo inexistente")
        void deveRetornarErroSeEmprestimoNaoExistir() {
            double resultado = bibliotecaService.realizarDevolucao(livro1, "UserGhost", LocalDate.now());

            assertEquals(-1.0, resultado, "Deve retornar -1.0 indicando que não achou o empréstimo");
        }
    }
}