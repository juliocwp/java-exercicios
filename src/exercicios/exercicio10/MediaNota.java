package com.juliocwp.exercicios.exercicio10;

import java.util.Scanner;

public class MediaNota {
    // 10 - Faça um algoritmo que leia três notas obtidas por um aluno, e imprima na tela a média das notas.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira sua primeira nota: ");
        double primeiraNota = scanner.nextDouble();
        System.out.println("Insira sua segunda nota: ");
        double segundaNota = scanner.nextDouble();
        System.out.println("Insira sua terceira nota: ");
        double terceiraNota = scanner.nextDouble();

        double media = (primeiraNota + segundaNota + terceiraNota) / 3;
        System.out.printf("Sua média é: %.1f%n", media);
        scanner.close();
    }
}
