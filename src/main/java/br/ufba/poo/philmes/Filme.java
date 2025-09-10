package br.ufba.poo.philmes;

public class Filme {
	protected String titulo;
	//protected int preco;
	//protected int prazo;
	/*
	public Filme(String titulo, int preco, int prazo) {
		super();
		this.titulo = titulo;
		this.preco = preco;
		this.prazo = prazo;
	}*/
	public Filme(String titulo) {
		super();
		this.titulo = titulo;
	}
	
	public String getTitulo() {
		return titulo;
	}
	public int getPreco() {
		return 3;
	}
	public int getPrazo() {
		return 2;
	}
	@Override
	public String toString() {
		return titulo + ";" + getPreco() + ";" + getPrazo();
		//return super.toString();
	}
}
