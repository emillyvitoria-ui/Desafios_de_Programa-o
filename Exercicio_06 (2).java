package Desafios_de_programacao;

public class Exercicio_06 { public static void main(String[] args) {

    System.out.println("TABUADA DE 1 A 10");

    for (int i = 1; i <= 10; i++) {

        for (int j = 1; j <= 10; j++) {
            System.out.printf("%4d", i * j);
        }

        System.out.println();
    }
}
}
