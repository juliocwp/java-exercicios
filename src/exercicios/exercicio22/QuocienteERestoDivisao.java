package com.juliocwp.exercicios.exercicio22;

import java.util.Scanner;

public class QuocienteERestoDivisao {
    // 22 - Faça um algoritmo que leia dois valores inteiros A e B, imprima na tela o quociente e o resto da divisão inteira entre eles.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("insira um valor inteiro (A): ");
        int valorA = scanner.nextInt();
        System.out.println("insira um valor inteiro (B): ");
        int valorB = scanner.nextInt();
        int divisaoAEB = valorA / valorB;
        int restoDivisaoAEB = valorA % valorB;
        System.out.println("Quociente: " + divisaoAEB);
        System.out.println("Resto da divisão: " + restoDivisaoAEB);
        scanner.close();
    }
}
