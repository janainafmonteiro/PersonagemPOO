public class Vilao extends Personagem {
	public Vilao(String nome, int idade){
		super(nome, idade);
	}
	
	@Override
	public void saudacao(){
		System.out.println("Cuidado! Eu sou o terrível " + getNome());
	}
}