package estruturasprecondicionada;

import java.util.Scanner;

public class exemplo6 {

	public static void main(String[] args) {
	
		        Scanner ler = new Scanner(System.in);

		        int contador = 0;
		        int maiores = 0;

		        while (contador < 20) {
		            System.out.print("Digite a idade: ");
		            int idade = ler.nextInt();

		            if (idade >= 18) {
		                maiores++;
		            }

		            contador++;
		        }

		        System.out.println("Quantidade de maiores de idade: " + maiores);
		    }
		

	
}
