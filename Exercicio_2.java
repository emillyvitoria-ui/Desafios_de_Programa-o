package Desafios_de_Programação_Lógica;

import java.util.Scanner;

public class Exercicio_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual o numero?");
        int n = sc.nextInt();
        if (n < 1 || n > 399) return;

        while (n >= 100) { System.out.print("C"); n -= 100; }
        if (n >= 90) { System.out.print("XC"); n -= 90; }
        if (n >= 50) { System.out.print("L"); n -= 50; }
        if (n >= 40) { System.out.print("XL"); n -= 40; }
        while (n >= 10) { System.out.print("X"); n -= 10; }
        if (n >= 9) { System.out.print("IX"); n -= 9; }
        if (n >= 5) { System.out.print("V"); n -= 5; }
        if (n >= 4) { System.out.print("IV"); n -= 4; }
        while (n >= 1) { System.out.print("I"); n -= 1; }
    }
}

