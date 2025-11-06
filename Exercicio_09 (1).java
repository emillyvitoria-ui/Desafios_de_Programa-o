package Desafios_de_programacao;

import java.util.Scanner;

public class Exercicio_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int num = sc.nextInt();
        int n = num;

        System.out.println("Fatores primos de " + n + ":");

        int divisor = 2;
        while (num > 1) {
            int contador = 0;

            do {
                if (num % divisor == 0) {
                    contador++;
                    num = num / divisor;
                } else {
                    break;
                }
            } while (true);

            if (contador > 0) {
                System.out.println(divisor + "^" + contador);
            }

            divisor++;
        }

        sc.close();
    }
}
