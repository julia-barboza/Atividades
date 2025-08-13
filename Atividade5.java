package Atividades;

import java.util.Random;

public class Atividade5 {
    public static void main(String[] args) {
        Random random = new Random();
        int numero;
        int tentativas = 0;

        do {
            numero = random.nextInt(6) + 1; 
            tentativas++;
            System.out.println("Tentativa " + tentativas + ": saiu " + numero);
        } while (numero != 6);

        System.out.println("saiu 6 após " + tentativas + " tentativas");
    }
}
