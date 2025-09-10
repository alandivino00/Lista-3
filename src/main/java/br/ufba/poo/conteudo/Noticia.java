package br.ufba.poo.conteudo;

public class Noticia extends Conteudo {
	private String autor;
	private Data data;
	
	public Noticia(String titulo, String corpo, String autor, Data data) {
		//o super esta chamando o construtor de Conteudo que passa titulo e corpo como parametro
		super(titulo, corpo);
		//this.titulo = titulo;
		//this.corpo = corpo;
		this.autor = autor;
		this.data = data;
	}

	public String getAutor() {
		return autor;
	}

	public Data getData() {
		return data;
	}
	
}
