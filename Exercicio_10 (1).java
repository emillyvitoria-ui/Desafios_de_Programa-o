package Desafios_de_programacao;

import java.util.Random;
import java.util.Scanner;

public class Exercicio_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1; // entre 1 e 100
        int tentativas = 0;
        int palpite = 0;

        System.out.println("=== Jogo de Adivinhação ===");
        System.out.println("Tente adivinhar o número secreto entre 1 e 100!");

        int minimo = 1;
        int maximo = 100;

        while (palpite != numeroSecreto) {
            System.out.print("Digite seu palpite: ");
            palpite = sc.nextInt();
            tentativas++;

            if (palpite < numeroSecreto) {
                System.out.println("É MAIOR!");
                minimo = palpite + 1;
            } else if (palpite > numeroSecreto) {
                System.out.println("É MENOR!");
                maximo = palpite - 1;
            } else {
                System.out.println("Parabéns! Você acertou!");
                System.out.println("O número secreto era: " + numeroSecreto);
                System.out.println("Número de tentativas: " + tentativas);
            }
        }

        int tentativasIdeais = (int) (Math.log(100) / Math.log(2));

        System.out.println("Eficiência do jogador:");
        if (tentativas <= tentativasIdeais + 2) {
            System.out.println("Você foi eficiente! (próximo da lógica da busca binária)");
        } else {
            System.out.println("Você foi ineficiente. Tente dividir melhor o intervalo da próxima vez!");
        }

        sc.close();
    }
}
