package br.com.senai.biblioteca.model;

import java.time.LocalDate;

public class Emprestimo {
	private final Livro livro;
	private final String usuarioId;
	private final LocalDate dataEmprestimo;
	private final LocalDate dataPrevistaDevolucao;
	private LocalDate dataRealDevolucao;

	public Emprestimo(Livro livro, String usuarioId, LocalDate dataEmprestimo, int diasPrazo) {
		this.livro = livro;
		this.usuarioId = usuarioId;
		this.dataEmprestimo = dataEmprestimo;
		this.dataPrevistaDevolucao = dataEmprestimo.plusDays(diasPrazo);
	}

	public Livro getLivro() {
		return livro;
	}

	public String getUsuarioId() {
		return usuarioId;
	}

	public LocalDate getDataEmprestimo() {
		return dataEmprestimo;
	}

	public LocalDate getDataPrevistaDevolucao() {
		return dataPrevistaDevolucao;
	}

	public LocalDate getDataRealDevolucao() {
		return dataRealDevolucao;
	}

	public void marcarComoDevolvido(LocalDate dataReal) {
		this.dataRealDevolucao = dataReal;
	}
	
	public boolean isDevolvido() {
		return dataRealDevolucao != null;
	}

	public long diasDeAtraso(LocalDate dataAtual) {
		if (!isDevolvido()) {
			return dataAtual.isAfter(dataPrevistaDevolucao)
					? dataAtual.toEpochDay() - dataPrevistaDevolucao.toEpochDay()
					: 0;
		}
		return dataRealDevolucao.isAfter(dataPrevistaDevolucao)
				? dataRealDevolucao.toEpochDay() - dataPrevistaDevolucao.toEpochDay()
				: 0;
	}
}