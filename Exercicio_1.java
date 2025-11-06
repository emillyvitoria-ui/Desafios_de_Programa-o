package Desafios_de_Programação_Lógica;

import java.util.Scanner;

public class Exercicio_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Quantos números terá a sequência?");
        int n = sc.nextInt();

        long a = 0, b = 1;
        System.out.println("O número escolhido é:" +n);

        for (int i = 1; i<n; i++) {
            System.out.println(a +"");
            long resultado = a + b;
            a = b;
            b = resultado;
        }

    }
}
