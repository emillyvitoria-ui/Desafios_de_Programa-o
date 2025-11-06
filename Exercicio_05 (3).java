package Desafios_de_programacao;

import java.util.Scanner;

public class Exercicio_05 { public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite um número: ");
    int n = sc.nextInt();

    for (int i = 1; i <= n; i++) {
        for (int esp = i; esp < n; esp++) {
            System.out.print(" ");
        }
        for (int j = 1; j <= i; j++) {
            System.out.print(i);
        }
        System.out.println();
    }
}
}
