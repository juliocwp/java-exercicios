package com.juliocwp.exercicios.exercicio20;

import java.util.Scanner;

public class ImpressaoTabuada {
    // 20 - Faça um algoritmo que receba um valor inteiro e imprima na tela a sua tabuada.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira um valor inteiro para ver sua tabuada: ");
        int valor = scanner.nextInt();
        System.out.println("Tabuada do " + valor + ":");


        for (int i = 1; i <= 10; i++) {
            int resultado = valor * i;
            System.out.println(valor + " x " + i + " = " + resultado);
        }
        scanner.close();
    }
}
