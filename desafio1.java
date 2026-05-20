package exemplowhile;

import java.util.Random;
import java.util.Scanner;

public class desafio1 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		int numero;
		int tentativa = 0;
		int palpite = 0;
		
		System.out.println("informe um numero de 1 a 100");
		ler.nextInt();

		numero = ale.nextInt(1, 100);

		while (numero != palpite) {
			if (palpite < numero) {
				System.out.println("o numero é maior. tenta de novo");
				palpite = ler.nextInt();
			}
			else {
				System.out.println("o numero é menor. tenta de novo");
				palpite = ler.nextInt();
				}
			tentativa++;
			}
		if (palpite == numero) {
			System.out.println("vc acertou");
			System.out.println("tentativas: " + tentativa);
		}
		ler.close();
	}
}