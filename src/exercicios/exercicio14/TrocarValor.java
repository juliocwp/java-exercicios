package com.juliocwp.exercicios.exercicio14;

import java.util.Scanner;

public class TrocarValor {
    // 14 - Faça um algoritmo que receba um valor A e B, e troque o valor de A por B e o valor de B por A e imprima na tela os valores.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("(A) Digite um valor: ");
        double valorA = scanner.nextDouble();
        System.out.println("(B) Digite um valor: ");
        double valorB = scanner.nextDouble();

        double variavelTemporaria = valorA;
        valorA = valorB;
        valorB = variavelTemporaria;

        System.out.println("---Valores invertidos---");
        System.out.println("Valor (A): " + valorA);
        System.out.println("Valor (B): " + valorB);
        scanner.close();
    }
}
