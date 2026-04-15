package br.com.senai.biblioteca.model;

public class Livro {
	private final String titulo;
	private final String autor;
	private final String isbn;
	private final int anoPublicacao;

	public Livro(String titulo, String autor, String isbn, int anoPublicacao) {
		this.titulo = titulo;
		this.autor = autor;
		this.isbn = isbn;
		this.anoPublicacao = anoPublicacao;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public String getIsbn() {
		return isbn;
	}

	public int getAnoPublicacao() {
		return anoPublicacao;
	}

	public boolean isClassico() {
		return anoPublicacao < 1980;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Livro livro = (Livro) obj;
		return isbn.equals(livro.isbn);
	}

	@Override
	public int hashCode() {
		return isbn.hashCode();
	}
}