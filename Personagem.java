public class Personagem {
  private String nome;
	private int idade;
  private static int quantidadePersonagens;

  public Personagem(String nome, int idade){
    this.nome = nome;
    this.idade = idade;
    quantidadePersonagens++;
  }
	public String getNome() { 
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
public int getIdade() { 
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
public int getQuantidadePersonagem() { 
		return quantidadePersonagens;
	}
  public void saudacao(){
    System.out.println("Olá!, meu nome é " + nome + " e minha idade é: " + idade);
  }
}
