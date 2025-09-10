package br.ufba.poo.philmes;

public class FilmeInfantil extends Filme {
	public FilmeInfantil(String titulo) {
		super(titulo);
		//this.titulo = titulo;
	}
	
	public int getPreco() {
		return 4;
	}
	public int getPrazo() {
		return 4;
	}
	@Override
	public String toString() {
		return titulo + ";" + 4 + ";" + 4;
		//return super.toString();
	}
}
