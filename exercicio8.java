package estruturasprecondicionada;

import java.util.Scanner;

public class exercicio8 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int i = 0;
		int numero;
		System.out.println("digite o numero");
		numero = ler.nextInt();
		String nome;
		System.out.println("digite o nome");
		nome = ler.next();
		while(i < numero ) {
			System.out.println(nome);
			i++;
		}

	}

}
