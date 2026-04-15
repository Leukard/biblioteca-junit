package br.com.senai.biblioteca.service;

import br.com.senai.biblioteca.model.Emprestimo;
import br.com.senai.biblioteca.model.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Testes Unitários - Calculadora de Multas")
class MultaCalculatorTest {

    private MultaCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new MultaCalculator();
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0.0",    // Sem atraso = R$ 0
            "5, 10.0",   // 5 dias x R$ 2,00 = R$ 10,00
            "10, 30.0",  // 10 dias x R$ 3,00 = R$ 30,00
            "20, 50.0"   // Mais de 15 dias (limita em R$ 50,00)
    })
    @DisplayName("Deve calcular o valor da multa com base nos dias de atraso")
    void deveCalcularMulta(int diasDeAtraso, double multaEsperada) {

        // 1. Arrange: Construímos os objetos que o método do professor exige
        Livro livro = new Livro("O Hobbit", "Tolkien", "123", 1937);
        LocalDate dataEmprestimo = LocalDate.of(2024, 1, 1);
        int prazoEmDias = 10; // A devolução ideal seria dia 11/01/2024

        Emprestimo emprestimo = new Emprestimo(livro, "Usuario123", dataEmprestimo, prazoEmDias);

        // A mágica acontece aqui: A data de devolução simulada será a data ideal + os dias de atraso da nossa tabela CsvSource
        LocalDate dataDevolucaoSimulada = dataEmprestimo.plusDays(prazoEmDias).plusDays(diasDeAtraso);

        // 2. Act: Passamos o objeto Emprestimo e a Data, exatamente como o erro pediu!
        double multaCalculada = calculator.calcularMulta(emprestimo, dataDevolucaoSimulada);

        // 3. Assert: Verifica se o valor calculado bate com o esperado
        assertEquals(multaEsperada, multaCalculada, "O cálculo falhou para " + diasDeAtraso + " dias de atraso.");
    }
}