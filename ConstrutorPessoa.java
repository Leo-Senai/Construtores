package Construtores;

public class ConstrutorPessoa {
	public static void main(String[] args) {
		Pessoa jogador = new Pessoa("Wellington");
		Pessoa jogador1 = new Pessoa(31);
		Pessoa jogador2 = new Pessoa("Wellington", 31);

		System.out.println(jogador.getNome());
		System.out.println(jogador1.getIdade());
		System.out.println(jogador2.getNome()+ jogador2.getIdade());
	}
}
