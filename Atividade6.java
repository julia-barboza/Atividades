package Atividades;

import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int pontuacao = 0;
        String resposta;

        System.out.println("Quiz Nerd:");

        System.out.println("1) Qual é o nome do protagonista de One Piece?");
        System.out.print("Resposta: ");
        resposta = ler.nextLine();
        if (resposta.equalsIgnoreCase("Luffy")) {
            pontuacao++;
            System.out.println("Correto!");
        } else {
            System.out.println("Errado! Resposta certa: Luffy");
        }

        System.out.println("\n2) Quem fundou a Akatsuki original?");
        System.out.print("Resposta: ");
        resposta = ler.nextLine();
        if (resposta.equalsIgnoreCase("Yahiko")) {
            pontuacao++;
            System.out.println("Correto!");
        } else {
            System.out.println("Errado! Resposta certa: Yahiko");
        }

        System.out.println("\n3) Qual é o nome do planeta natal do Superman?");
        System.out.print("Resposta: ");
        resposta = ler.nextLine();
        if (resposta.equalsIgnoreCase("Krypton")) {
            pontuacao++;
            System.out.println("Correto!");
        } else {
            System.out.println("Errado! Resposta certa: Krypton");
        }

        System.out.println("\n Resultado Final");
        System.out.println("Sua pontuação: " + pontuacao + " de 3");

        ler.close();
    }
}
