package exemplowhile;

import java.util.Random;
import java.util.Scanner;

public class desafio4 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();

		int numero = 0;
		int tesouro = 0;
		int dragao;

		dragao = ale.nextInt(3) + 1;

		while (numero != dragao) {
			System.out.println(" escolha seu caminho 1-frente 2-direita 3-esquerda");
			numero = ler.nextInt();
			System.out.println("Tesouro encontrado! ");
			
			tesouro ++;

			
		}
		System.out.println("Voce Perdeu ! encontrou o Dragao");
		System.out.println("Sua pontuação: "+ tesouro);
		ler.close();
	}
}
