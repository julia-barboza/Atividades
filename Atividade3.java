package Atividades;

import java.util.Scanner;

public class Atividade3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Você é legal? (responda com sim ou não): ");
		String resposta = scanner.nextLine();

		if (resposta.equals("sim") || resposta.equals("Sim")) {
			System.out.println("Você merece um bombom ❤️");
		} else {
			System.out.println("Todo mundo tem seus dias 😅");
		}

		scanner.close();
	}
}
