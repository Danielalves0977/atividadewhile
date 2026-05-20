package exemplowhile;

import java.util.Scanner;

public class desafio5 {
public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	
	int notas=0;
	int questao=10;
	int alternativa=5;
	
	
	System.out.println("escolha um numero 1-A 2-B 3-C 4-D 5-E");
	
	while(alternativa!=notas) {
		System.out.println("Informe a Resposta?");
		ler.nextInt();
		notas++;
		
		switch (questao) {
		case 1:
			System.out.println("resposta certa é A");
		case 2:
			System.out.println("resposta certa B");
		case 3:
			System.out.println("resposta certa é C");
		case 4:
			System.out.println("resposta certa é D");
		case 5:
			System.out.println("resposta certa é E");
		case 6:
			System.out.println("resposta certa é E");
		case 7:
			System.out.println("resposta certa é D");
		case 8:
			System.out.println("resposta certa é C");
		case 9:
			System.out.println("resposta certa é B");
		case 10:
			System.out.println("resposta certa é A");
			default:
				System.out.println("a resposta esta certa");
		}
		
	}
	ler.close();
}
}
