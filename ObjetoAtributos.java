package Aula16Get_Set;

public class ObjetoAtributos {

	public static void main(String[] args) {
		Aviao objeto1 = new Aviao();
		Aviao objeto2 = new Aviao();
		Aviao objeto3 = new Aviao();
		Aviao objeto4 = new Aviao();

		objeto1.setNome("Boing-777");
		objeto1.setCapacidade("350");
		objeto1.setTipo("Avião de Transporte");
		objeto1.setCor("Cinza");

		objeto2.setNome("AirBus-A340-600");
		objeto2.setCapacidade("400");
		objeto2.setTipo("Avião de Transporte");
		objeto2.setCor("Branco");

		objeto3.setNome("F-22 Raptor");
		objeto3.setCapacidade("01");
		objeto3.setTipo("Avião de Guerra");
		objeto3.setCor("Cinza");

		objeto4.setNome("Cessna-172");
		objeto4.setCapacidade("04");
		objeto4.setTipo("Avião de Treinamento");
		objeto4.setCor("Branco");

		System.out.println("Avião-01");
		System.out.println(objeto1.getNome());
		System.out.println(objeto1.getCapacidade());
		System.out.println(objeto1.getTipo());
		System.out.println(objeto1.getCor());
		System.out.println("");

		System.out.println("Avião-02");
		System.out.println(objeto2.getNome());
		System.out.println(objeto2.getCapacidade());
		System.out.println(objeto2.getTipo());
		System.out.println(objeto2.getCor());
		System.out.println("");

		System.out.println("Avião-03");
		System.out.println(objeto3.getNome());
		System.out.println(objeto3.getCapacidade());
		System.out.println(objeto3.getTipo());
		System.out.println(objeto3.getCor());
		System.out.println("");

		System.out.println("Avião-04");
		System.out.println(objeto4.getNome());
		System.out.println(objeto4.getCapacidade());
		System.out.println(objeto4.getTipo());
		System.out.println(objeto4.getCor());

	}

}