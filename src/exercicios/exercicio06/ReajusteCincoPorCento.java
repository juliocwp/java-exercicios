package com.juliocwp.exercicios.exercicio06;

import java.util.Scanner;

public class ReajusteCincoPorCento {
    // 6 - Faça um algoritmo que leia um valor qualquer e imprima na tela com um reajuste de 5%.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("insira um valor: ");
        double valorUsuario = scanner.nextDouble();
        double reajuste = valorUsuario * 1.05;
        System.out.println("O valor com reajuste de 5% é: " + reajuste);
        scanner.close();
    }
}
