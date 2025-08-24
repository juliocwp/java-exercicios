package com.juliocwp.exercicios.exercicio15;

import java.util.Scanner;

public class TempoDeVidaPessoa {
    //15 - Faça um algoritmo que leia o ano em que uma pessoa nasceu, imprima na tela quantos anos, meses e dias essa pessoa ja viveu.
    //Leve em consideração o ano com 365 dias e o mês com 30 dias.
    //(Ex: 5 anos, 2 meses e 15 dias de vida)
    public static void main(String[] args) {
        int anoAtual = 2025;
        int mesAtual = 8;
        int diaAtual = 24;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escreva em que ano você nasceu: ");
        int anoNascimento = scanner.nextInt();

        System.out.println("Escreva o mês que você nasceu (1-12): ");
        int mesNascimento = scanner.nextInt();

        System.out.println("Escreva o dia que você nasceu: ");
        int diaNascimento = scanner.nextInt();

        int totalDiasNascimento = (anoNascimento * 365) + (mesNascimento * 30) + diaNascimento;
        int totalDiasAtual = (anoAtual * 365) + (mesAtual * 30) + diaAtual;

        int diasTotais = totalDiasAtual - totalDiasNascimento;

        int anosVividos = diasTotais / 365;
        int diasRestantes = diasTotais % 365;

        int mesesVividos = diasRestantes / 30;
        int diasFinais = diasRestantes % 30;

        System.out.println("Você viveu " + anosVividos + " anos, " + mesesVividos + " meses e " + diasFinais + " dias.");
        scanner.close();
    }
}
