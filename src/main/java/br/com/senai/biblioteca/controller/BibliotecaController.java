package br.com.senai.biblioteca.controller;

import br.com.senai.biblioteca.model.Livro;
import br.com.senai.biblioteca.service.BibliotecaService;
import java.time.LocalDate;

public class BibliotecaController {
	private final BibliotecaService bibliotecaService;

	public BibliotecaController() {
		this.bibliotecaService = new BibliotecaService();
	}

	public BibliotecaController(BibliotecaService service) {
		this.bibliotecaService = service;
	}

	public String processarEmprestimo(String titulo, String autor, String isbn, int ano, String usuarioId,
			int diasPrazo) {
		Livro livro = new Livro(titulo, autor, isbn, ano);
		bibliotecaService.adicionarLivro(livro);

		boolean sucesso = bibliotecaService.realizarEmprestimo(livro, usuarioId, diasPrazo);
		if (sucesso) {
			return "Empréstimo realizado com sucesso";
		} else {
			return "Falha ao realizar empréstimo";
		}
	}

	public String gerarRelatorioBiblioteca() {
		int totalLivros = bibliotecaService.getAcervo().size();
		int emprestimosAtivos = bibliotecaService.getEmprestimosAtivos().size();
		int livrosClassicos = bibliotecaService.contarLivrosClassicos();

		return String.format("Relatório: %d livros, %d empréstimos ativos, %d clássicos", totalLivros,
				emprestimosAtivos, livrosClassicos);
	}

	public BibliotecaService getService() {
		return bibliotecaService;
	}
}