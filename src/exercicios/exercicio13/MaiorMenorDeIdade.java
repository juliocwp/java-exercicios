package com.juliocwp.exercicios.exercicio13;

import java.util.Scanner;

public class MaiorMenorDeIdade {
    // 13 - Faça algoritmo que leia o nome e a idade de uma peso e imprima na tela o nome da pessoa e se ela é maior ou menor de idade.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Insira sua idade: ");
        int idade = scanner.nextInt();
        if (idade >= 18) {
            System.out.println("Parabéns " + nome + ", você é maior de idade!");
        } else {
            System.out.println("Infelizmente " + nome + ", você é menor de idade :(");
        }
        scanner.close();
    }
}
