package Atividades;

import java.util.Random;

public class Atividade7 {

	public static void main(String[] args) {
		Random rand = new Random();
		int degrauRapunzel = rand.nextInt(20) + 1;
		int degrauAtual = 0;

		System.out.println("O personagem começa a subir a escada para encontrar Rapunzel");

		do {
			degrauAtual++;
			System.out.println("Subindo para o degrau " + degrauAtual );

			if (degrauAtual == degrauRapunzel) {
				System.out.println("Chegou! Rapunzel está no degrau " + degrauAtual);
				break;
			}
		} while (degrauAtual < 20);
	}
}
