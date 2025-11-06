package Desafios_de_Programação_Lógica;

import java.util.Scanner;

public class Exercicio_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor:");
        int valor = sc.nextInt();

        int notas50 = 0, notas10 = 0, notas2 = 0;

        while (valor >= 50) {
            valor -= 50;
            notas50++;
        }
        while (valor >= 10) {
            valor -= 10;
            notas10++;
        }
        while (valor >= 2) {
            valor -= 2;
            notas2++;
        }

        System.out.println("Notas de R$50: " + notas50);
        System.out.println("Notas de R$10: " + notas10);
        System.out.println("Notas de R$2: " + notas2);

        if (valor != 0) {
            System.out.println("Valor restante que não pode ser sacado com as cédulas disponíveis: " + valor);
        }

    }}
