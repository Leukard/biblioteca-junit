package br.com.senai.biblioteca.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes Unitários - Entidade Emprestimo")
class EmprestimoTest {

    private Livro livro;
    private Emprestimo emprestimo;
    private LocalDate dataEmprestimo;
    private int prazoPadraoEmDias;

    // O @BeforeEach roda antes de cada @Test, garantindo que nenhum teste suje os dados do outro
    @BeforeEach
    void setUp() {
        livro = new Livro("O Programador Pragmático", "Andrew Hunt", "999888", 1999);
        dataEmprestimo = LocalDate.of(2024, 5, 1);
        prazoPadraoEmDias = 10; // Devolução prevista para 11/05/2024

        emprestimo = new Emprestimo(livro, "Maria Oliveira", dataEmprestimo, prazoPadraoEmDias);
    }

    @Test
    @DisplayName("Deve inicializar um novo empréstimo com status 'não devolvido'")
    void deveInicializarNaoDevolvido() {
        // Verifica se a flag de devolvido é falsa
        assertFalse(emprestimo.isDevolvido(), "Um novo empréstimo não deve nascer com status de devolvido");

        // Verifica se a data real de devolução está nula (já que ainda não foi entregue)
        assertNull(emprestimo.getDataRealDevolucao(), "A data real de devolução deve ser nula inicialmente");
    }

    @Test
    @DisplayName("Deve registrar a devolução corretamente ao ser marcado como devolvido")
    void deveMarcarComoDevolvido() {
        LocalDate dataDaEntrega = LocalDate.of(2024, 5, 8); // Entregou antes do prazo

        emprestimo.marcarComoDevolvido(dataDaEntrega);

        assertTrue(emprestimo.isDevolvido(), "O empréstimo deve constar como devolvido após a marcação");
        assertEquals(dataDaEntrega, emprestimo.getDataRealDevolucao(), "A data de devolução registrada deve bater com a data informada");
    }

    @Test
    @DisplayName("Deve retornar 0 dias de atraso se o livro estiver dentro do prazo")
    void deveRetornarZeroAtrasoDentroDoPrazo() {
        // Simulando que hoje é dia 10/05 (1 dia antes do vencimento)
        LocalDate dataAtual = LocalDate.of(2024, 5, 10);

        long atraso = emprestimo.diasDeAtraso(dataAtual);

        assertEquals(0, atraso, "Não deve registrar atraso se a data atual for menor ou igual à prevista");
    }

    @Test
    @DisplayName("Deve calcular corretamente os dias de atraso quando o prazo for estourado")
    void deveCalcularDiasDeAtrasoEstourado() {
        // Simulando que hoje é dia 16/05 (Prazo era 11/05, logo são 5 dias de atraso)
        LocalDate dataAtual = LocalDate.of(2024, 5, 16);

        long atraso = emprestimo.diasDeAtraso(dataAtual);

        // Lembra do bug do "+ 1" que você consertou? Se não tivesse consertado, esse teste falharia esperando 5 e recebendo 6!
        assertEquals(5, atraso, "Deve retornar exatamente 5 dias de atraso");
    }
}