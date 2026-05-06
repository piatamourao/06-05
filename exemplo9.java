package estruturasprecondicionada;

import java.util.Scanner;

public class exemplo9 {

	public static void main(String[] args) {
		
		        Scanner ler = new Scanner(System.in);

		        char[] gabarito = {'A','B','C','D','E','A','B','C','D','E'};

		        int totalAlunos = 0;
		        int somaNotas = 0;

		        char opcao = 'S';

		        while (opcao == 'S') {
		            int acertos = 0;
		            int i = 0;

		            System.out.println("\n--- Novo Aluno ---");

		           
		            while (i < 10) {
		                System.out.print("Resposta da questão " + (i + 1) + ": ");
		                char resposta = ler.next().toUpperCase().charAt(0);

		                if (resposta == gabarito[i]) {
		                    acertos++;
		                }

		                i++;
		            }

		            System.out.println("Total de acertos: " + acertos);
		            System.out.println("Nota final: " + acertos);

		            somaNotas += acertos;
		            totalAlunos++;

		            System.out.print("Outro aluno vai utilizar o sistema? (S/N): ");
		            opcao = ler.next().toUpperCase().charAt(0);
		        }

		        double media = (double) somaNotas / totalAlunos;

		        System.out.println("\n=== RESULTADO FINAL ===");
		        System.out.println("Total de alunos: " + totalAlunos);
		        System.out.println("Média da turma: " + media);

		        ler.close();
	}
}
