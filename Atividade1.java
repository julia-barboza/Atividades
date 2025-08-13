package Atividades;

import java.util.Scanner;

public class Atividade1 {

	public static void main(String[] args) {

		int xp;
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite o nome do personagem: ");
		ler.nextLine();
		System.out.print("Digite o XP do jogador: ");

		if (ler.hasNextInt()) {
			xp = ler.nextInt();
			ler.close();

			if (xp <= 100) {
				System.out.println("Nível: Noob");
			} else if (xp <= 500) {
				System.out.println("Nível: Aprendiz");
			} else if (xp <= 1000) {
				System.out.println("Nível: Pro");
			} else {
				System.out.println("Nível: Lendário");
			}
		}
	}

}
