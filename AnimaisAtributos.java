package Aula16Get_Set;

public class AnimaisAtributos {

	public static void main(String[] args) {
		Animais animal1 = new Animais();
		Animais animal2 = new Animais();
		Animais animal3 = new Animais();
		Animais animal4 = new Animais();
		Animais animal5 = new Animais();

		animal1.setNome("Mimosa");
		animal1.setEspecie("Vaca");
		animal1.setClasse("Mamífero");
		animal1.setCor("Preto");

		animal2.setNome("Claudete");
		animal2.setEspecie("Cabra");
		animal2.setClasse("Mamífero");
		animal2.setCor("Marrom");

		animal3.setNome("Max");
		animal3.setEspecie("Cachorro");
		animal3.setClasse("Mamífero");
		animal3.setCor("Preto e marrom");

		animal4.setNome("Floco de Neve");
		animal4.setEspecie("Coelho");
		animal4.setClasse("Mamífero");
		animal4.setCor("Branco");

		animal5.setNome("Zazá");
		animal5.setEspecie("Galinha");
		animal5.setClasse("Ave");
		animal5.setCor("Branco");

		System.out.println("-------Animal01-------");
		System.out.println(animal1.getNome());
		System.out.println(animal1.getEspecie());
		System.out.println(animal1.getClasse());
		System.out.println(animal1.getCor());
		System.out.println("");
		System.out.println("----Ações do animal----");
		System.out.println(animal1.Frente());
		System.out.println(animal1.Direita());
		System.out.println(animal1.Esquerda());
		System.out.println(animal1.Tras());
		System.out.println("");

		System.out.println("-------Animal02-------");
		System.out.println(animal2.getNome());
		System.out.println(animal2.getEspecie());
		System.out.println(animal2.getClasse());
		System.out.println(animal2.getCor());
		System.out.println("");
		System.out.println("----Ações do animal----");
		System.out.println(animal2.Frente());
		System.out.println(animal2.Direita());
		System.out.println(animal2.Esquerda());
		System.out.println(animal2.Tras());
		System.out.println("");

		System.out.println("-------Animal03-------");
		System.out.println(animal3.getNome());
		System.out.println(animal3.getEspecie());
		System.out.println(animal3.getClasse());
		System.out.println(animal3.getCor());
		System.out.println("");
		System.out.println("----Ações do animal----");
		System.out.println(animal3.Frente());
		System.out.println(animal3.Direita());
		System.out.println(animal3.Esquerda());
		System.out.println(animal3.Tras());
		System.out.println("");

		System.out.println("-------Animal04-------");
		System.out.println(animal4.getNome());
		System.out.println(animal4.getEspecie());
		System.out.println(animal4.getClasse());
		System.out.println(animal4.getCor());
		System.out.println("");
		System.out.println("----Ações do animal----");
		System.out.println(animal4.Frente());
		System.out.println(animal4.Direita());
		System.out.println(animal4.Esquerda());
		System.out.println(animal4.Tras());
		System.out.println("");

		System.out.println("-------Animal05-------");
		System.out.println(animal5.getNome());
		System.out.println(animal5.getEspecie());
		System.out.println(animal5.getClasse());
		System.out.println(animal5.getCor());
		System.out.println("");
		System.out.println("----Ações do animal----");
		System.out.println(animal5.Frente());
		System.out.println(animal5.Direita());
		System.out.println(animal5.Esquerda());
		System.out.println(animal5.Tras());

	}
}
