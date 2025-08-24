package com.juliocwp.exercicios.exercicio11;

import java.util.Scanner;

public class AlunoAprovadoReprovado {
    // 11 - Faça um algoritmo que leia quatro notas obtidas por um aluno, calcule a média das nota obtidas, imprima na tela o nome do aluno e
    // se o aluno foi aprovado ou reprovado. Para o aluno ser considerado aprovado sua média final deve ser maior ou igual a 7.

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira seu nome: ");
        String nomeAluno = scanner.nextLine();
        System.out.println("Insira sua primeira nota: ");
        double primeiraNota = scanner.nextDouble();
        System.out.println("Insira sua segunda nota: ");
        double segundaNota = scanner.nextDouble();
        System.out.println("Insira sua terceira nota: ");
        double terceiraNota = scanner.nextDouble();
        System.out.println("Insira sua quarta nota: ");
        double quartaNota = scanner.nextDouble();

        double media = (primeiraNota + segundaNota + terceiraNota + quartaNota) / 4;
        if (media >= 7) {
            System.out.println("Parabéns " + nomeAluno + " você foi aprovado!");
        } else {
            System.out.println("Infelizmente " + nomeAluno + " você foi reprovado :(");
        }
        scanner.close();
    }
}
