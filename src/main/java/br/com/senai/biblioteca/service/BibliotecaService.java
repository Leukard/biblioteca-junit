package br.com.senai.biblioteca.service;

import br.com.senai.biblioteca.model.Livro;
import br.com.senai.biblioteca.model.Emprestimo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BibliotecaService {
	private final List<Livro> acervo = new ArrayList<>();
	private final List<Emprestimo> emprestimos = new ArrayList<>();
	private final MultaCalculator multaCalculator;

	public BibliotecaService() {
		this.multaCalculator = new MultaCalculator();
	}

	public void adicionarLivro(Livro livro) {
		if (livro != null && !acervo.contains(livro)) {
			acervo.add(livro);
		}
	}

	public List<Livro> buscarPorTitulo(String titulo) {
		if (titulo == null || titulo.trim().isEmpty()) {
			return new ArrayList<>();
		}
		return acervo.stream().filter(livro -> livro.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
				.collect(Collectors.toList());
	}

	public List<Livro> buscarPorAutor(String autor) {
		if (autor == null || autor.trim().isEmpty()) {
			return new ArrayList<>();
		}
		return acervo.stream().filter(livro -> livro.getAutor().toLowerCase().contains(autor.toLowerCase()))
				.collect(Collectors.toList());
	}

	public boolean isLivroDisponivel(Livro livro) {
		return emprestimos.stream().noneMatch(emp -> emp.getLivro().equals(livro) && !emp.isDevolvido());
	}

	public int contarLivrosClassicos() {
		return (int) acervo.stream().filter(Livro::isClassico).count();
	}

	public boolean realizarEmprestimo(Livro livro, String usuarioId, int diasPrazo) {
		if (livro == null || usuarioId == null || usuarioId.trim().isEmpty()) {
			return false;
		}

		if (!isLivroDisponivel(livro)) {
			return false;
		}

		Emprestimo emprestimo = new Emprestimo(livro, usuarioId, LocalDate.now(), diasPrazo);
		emprestimos.add(emprestimo);
		return true;
	}

	public double realizarDevolucao(Livro livro, String usuarioId, LocalDate dataDevolucao) {
		Emprestimo emprestimo = emprestimos.stream().filter(
				emp -> emp.getLivro().equals(livro) && emp.getUsuarioId().equals(usuarioId) && !emp.isDevolvido())
				.findFirst().orElse(null);

		if (emprestimo == null) {
			return -1;
		}

		emprestimo.marcarComoDevolvido(dataDevolucao);
		return multaCalculator.calcularMulta(emprestimo, dataDevolucao);
	}

	public List<Emprestimo> getEmprestimosAtivos() {
		return emprestimos.stream().filter(emp -> !emp.isDevolvido()).collect(Collectors.toList());
	}

	public List<Livro> getAcervo() {
		return new ArrayList<>(acervo);
	}

	public List<Emprestimo> getTodosEmprestimos() {
		return new ArrayList<>(emprestimos);
	}
}