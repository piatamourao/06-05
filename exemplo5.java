package estruturasprecondicionada;

import java.util.Scanner;

public class exemplo5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int i = 1;
		String nome ;
		System.out.println("digite seu nome");
		nome = ler.next();	
		while(i< 11 ) {
			 
			System.out.println(i+ "-" + nome  );
			i++;
		
		}

	}
}

