package Atividades;
import java.util.Scanner;
import java.util.Random;

public class Atividade2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int forcaRobo1, forcaRobo2;
        int pontosRobo1 = 0;
        int pontosRobo2 = 0;

        System.out.print("Digite a força do Robô 1 (1 a 100): ");
        forcaRobo1 = scanner.nextInt();

        System.out.print("Digite a força do Robô 2 (1 a 100): ");
        forcaRobo2 = scanner.nextInt();

        for (int i = 1; i <= 5; i++) {
            System.out.println("\nRodada " + i + ":");

            int ataqueRobo1 = random.nextInt(forcaRobo1) + 1;
            int ataqueRobo2 = random.nextInt(forcaRobo2) + 1;

            System.out.println("Robô 1 ataca com: " + ataqueRobo1);
            System.out.println("Robô 2 ataca com: " + ataqueRobo2);

            if (ataqueRobo1 > ataqueRobo2) {
                System.out.println("Robô 1 vence a rodada!");
                pontosRobo1++;
            } else if (ataqueRobo2 > ataqueRobo1) {
                System.out.println("Robô 2 vence a rodada!");
                pontosRobo2++;
            } else {
                System.out.println("Empate na rodada!");
            }
        }

        System.out.println("\n--- Placar Final ---");
        System.out.println("Robô 1: " + pontosRobo1 + " ponto(s)");
        System.out.println("Robô 2: " + pontosRobo2 + " ponto(s)");

        if (pontosRobo1 > pontosRobo2) {
            System.out.println("Robô 1 é o grande vencedor!");
        } else if (pontosRobo2 > pontosRobo1) {
            System.out.println("Robô 2 é o grande vencedor!");
        } else {
            System.out.println("A batalha terminou em empate!");
        }

        scanner.close();
    }
}
