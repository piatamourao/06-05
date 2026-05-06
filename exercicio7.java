	 package estruturasprecondicionada;

import java.util.Scanner;

public class exercicio7 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int i = 0;
		int numero;
		int soma = 0;
		while(i <= 10) {
		System.out.println("digite os números");
		
		numero = ler.nextInt();
		soma+=numero ;
		i++;
		}
		System.out.println("o resultado da soma é "+soma);
		
		
		}
	}

