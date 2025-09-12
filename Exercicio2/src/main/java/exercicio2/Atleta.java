package exercicio2;

public class Atleta {
	private String nome;
	private String posicao;
	private int idade;
	private char perna;
	
	public Atleta() {
		this.nome = "";
		this.idade = -1;
		this.posicao = "";
		this.perna = '*';
	}
	
	public Atleta( String nome, String posicao, int idade, char perna) {
		this.nome = nome;
		this.posicao = posicao;
		this.idade = idade;
		this.perna = perna;
	}

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getPosicao() {
		return posicao;
	}

	public void setPosicao(String posicao) {
		this.posicao = posicao;
	}
	
	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public char getPerna() {
		return perna;
	}

	public void setPerna(char perna) {
		this.perna = perna;
	}

	@Override
	public String toString() {
		return "Atleta [Nome: " + nome + ", Posição: " + posicao + ", Idade: " + idade + ", Perna: " + perna + "]";
	}	
}
