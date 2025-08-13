package Atividades;

import java.util.Random;

public class Atividade10 {
	public static void main(String[] args) {
		Random random = new Random();
		int vida1 = 100;
		int vida2 = 100;
		int rodada = 0;

		System.out.println("Torneio de Luta ");

		do {
			rodada++;
			System.out.println("Rodada " + rodada );

			int golpe1 = random.nextInt(20) + 1;
			vida2 -= golpe1;
			if (vida2 < 0)
				vida2 = 0;
			System.out.println("Personagem 1 causa " + golpe1 + " de dano. Vida do Personagem 2: " + vida2);

			if (vida2 == 0) {
				System.out.println("Personagem 1 venceu!");
				break;
			}
			int golpe2 = random.nextInt(20) + 1;
			vida1 -= golpe2;
			if (vida1 < 0)
				vida1 = 0;
			System.out.println("Personagem 2 causa " + golpe2 + " de dano. Vida do Personagem 1: " + vida1);

			if (vida1 == 0) {
				System.out.println("Personagem 2 venceu!");
				break;
			}

		} while (vida1 > 0 && vida2 > 0);

		System.out.println("\nFim do torneio!");
	}
}
