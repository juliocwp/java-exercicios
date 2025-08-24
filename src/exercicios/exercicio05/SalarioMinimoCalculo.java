package com.juliocwp.exercicios.exercicio05;

import java.util.Scanner;

public class SalarioMinimoCalculo {
    // 5 - Faça um algoritmo que leia o valor do salário mínimo e o valor do salário de um usuário, calcule quantos salários mínimos esse
    // usuário ganha e imprima na tela o resultado. (Base para o Salário mínimo R$ 1.293,20).
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o salário minimo: ");
        double salarioMinimo = scanner.nextDouble();
        System.out.println("Informe o seu salário: ");
        double salarioUsuario = scanner.nextDouble();
        double totalDeSalarios = salarioUsuario / salarioMinimo;
        System.out.printf("Você ganha %.1f salários mínimos", totalDeSalarios);
        scanner.close();
    }
}
