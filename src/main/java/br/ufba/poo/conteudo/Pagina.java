package br.ufba.poo.conteudo;

public class Pagina extends Conteudo {
	private String endereco;

	public Pagina(String titulo, String corpo, String endereco) {
		//o super esta chamando o construtor de Conteudo que passa titulo e corpo como parametro
		super(titulo, corpo);
		//this.titulo = titulo;
		//this.corpo = corpo;
		this.endereco = endereco;
	}

	public String getEndereco() {
		return endereco;
	}
	
}
