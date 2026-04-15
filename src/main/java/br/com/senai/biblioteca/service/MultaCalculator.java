package br.com.senai.biblioteca.service;

import br.com.senai.biblioteca.model.Emprestimo;
import java.time.LocalDate;

public class MultaCalculator {

	public double calcularMulta(Emprestimo emprestimo, LocalDate dataAtual) {
		long diasAtraso = emprestimo.diasDeAtraso(dataAtual);

		if (diasAtraso <= 0) {
			return 0.0;
		}

		double valorDiario;
		if (diasAtraso <= 7) {
			valorDiario = 2.0;
		} else if (diasAtraso <= 15) {
			valorDiario = 3.0;
		} else {
			valorDiario = 5.0;
		}

		double multaTotal = diasAtraso * valorDiario;
		return Math.min(multaTotal, 50.0);
	}

	public boolean isMultaAlta(double valorMulta) {
		return valorMulta >= 20.0;
	}
}