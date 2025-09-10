package br.ufba.poo.philmes;

public class FilmeLancamento extends Filme {
	public FilmeLancamento(String titulo) {
		super(titulo);
		//this.titulo = titulo;
	}
	
	public int getPreco() {
		return 5;
	}
	public int getPrazo() {
		return 1;
	}
	
	@Override
	public String toString() {
		return titulo + ";" + 5 + ";" + 1;
		//return super.toString();
	}
}
