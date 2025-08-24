package com.juliocwp.exercicios.exercicio04;

import java.util.Scanner;

public class InteiroAntecessorSucessor {
    // 4 - Faça um algoritmo que receba um número inteiro e imprima na tela o seu antecessor e o seu sucessor.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira um número inteiro: ");
        int numero = scanner.nextInt();
        int numeroAntecessor = numero - 1;
        int numeroSucessor = numero + 1;
        System.out.println("O antecessor do seu número é: "+numeroAntecessor);
        System.out.println("O sucessor do seu número é: "+numeroSucessor);
        scanner.close();
    }
}
