package com.juliocwp.exercicios.exercicio01;

import java.util.Scanner;

public class CalculadoraSimples {
    // 1 - Faça um algoritmo que leia os valores de A, B, C e em seguida imprima na tela a soma entre A e B é mostre se a soma é menor que C.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o valor A: ");
        double valorA = scanner.nextDouble();
        System.out.println("Insira o valor B: ");
        double valorB = scanner.nextDouble();
        System.out.println("Insira o valor C: ");
        double valorC = scanner.nextDouble();
        double soma = valorA + valorB;
        System.out.println("A soma entre A e B é igual a: " + soma);
        if (soma < valorC) {
            System.out.println("A soma de A + B é menor que C, pois C é igual a: " + valorC);
        } else {
            System.out.println("A soma de A + B não é menor que C.");
        }
        scanner.close();
    }
}
