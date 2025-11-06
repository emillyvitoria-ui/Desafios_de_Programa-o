package Desafios_de_programacao;

import java.util.Scanner;

public class Exercicio_08 { public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int opcao;

    do {
        System.out.println("=== Conversor Binário ↔ Decimal ===");
        System.out.println("1 - Decimal para Binário");
        System.out.println("2 - Binário para Decimal");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
        opcao = sc.nextInt();
        sc.nextLine();

        if (opcao == 1) {
            System.out.print("Digite um número decimal: ");
            int decimal = sc.nextInt();
            String binario = "";

            int num = decimal;
            if (num == 0) {
                binario = "0";
            } else {
                while (num > 0) {
                    int resto = num % 2;
                    binario = resto + binario;
                    num = num / 2;
                }
            }
            System.out.println("Binário: " + binario);
            System.out.println();

        } else if (opcao == 2) {
            System.out.print("Digite um número binário: ");
            String binario = sc.nextLine();
            int decimal = 0;
            int potencia = 1;


            for (int i = binario.length() - 1; i >= 0; i--) {
                char bit = binario.charAt(i);
                if (bit == '1') {
                    decimal += potencia;
                }
                potencia *= 2;
            }

            System.out.println("Decimal: " + decimal);
            System.out.println();
        } else if (opcao != 0) {
            System.out.println("Opção inválida!");
        }

    } while (opcao != 0);

    System.out.println("Encerrando o programa...");
    sc.close();
}
}
