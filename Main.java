
public class Main {
	public static void main(String[] args) {
    Personagem p1 = new Personagem("Jana", 21);
    System.out.println("Quantidade de Personagens: " + p1.getQuantidadePersonagem());

    Personagem p2 = new Personagem("Pedro", 18);
     System.out.println("Quantidade de Personagens: " + p1.getQuantidadePersonagem());

     Guerreiro guerreiro = new Guerreiro("Arthur", 16);

     guerreiro.usarEspada();
       System.out.println("Quantidade de Personagens: " + guerreiro.getQuantidadePersonagem());

    Vilao vilao = new Vilao("vilao", 23);
    vilao.saudacao();
  }
}