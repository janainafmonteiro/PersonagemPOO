public class Guerreiro extends Personagem {
    private int forca;

    public Guerreiro(String nome, int idade){
      super(nome, idade);
    }

    public void usarEspada() {
        System.out.println(getNome() + " atacou com a espada!");
    }
}