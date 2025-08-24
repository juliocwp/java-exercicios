package com.juliocwp.exercicios.exercicio08;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class InteirosOrdemDecrescente {
    // 8 - Faça um algoritmo que leia três valores inteiros diferentes e imprima na tela os valores em ordem decrescente.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("insira o primeiro valor inteiro: ");
        int valorUm = scanner.nextInt();
        System.out.println("insira o segundo valor inteiro: ");
        int valorDois = scanner.nextInt();
        System.out.println("insira o terceiro valor inteiro: ");
        int valorTres = scanner.nextInt();

        Integer[] numeros = {valorUm, valorDois, valorTres};
        Arrays.sort(numeros, Comparator.reverseOrder());
        System.out.println("Os valores em ordem decrescente são:");
        System.out.println(Arrays.toString(numeros));
        scanner.close();
    }
}
