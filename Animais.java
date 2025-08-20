package Aula16Get_Set;

public class Animais {
	String nome;
	String especie;
	String classe;
	String cor;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public String getClasse() {
		return classe;
	}

	public void setClasse(String classe) {
		this.classe = classe;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String Frente() {
		return "Andando para frente.";
	}

	public String Direita() {
		return "Andando para direita.";
	}

	public String Esquerda() {
		return "Andando para esquerda.";
	}

	public String Tras() {
		return "Andando para trás.";
	}

}
