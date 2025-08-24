package com.juliocwp.exercicios.exercicio07;

import java.util.Scanner;

public class ValoresBooleanos {
    // 7 - Faça um algoritmo que leia dois valores booleanos (lógicos) e determine se ambos são VERDADEIRO ou FALSO.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira um valor booleano(true/false): ");
        boolean valorA = scanner.nextBoolean();
        System.out.println("Insira outro valor booleano(true/false): ");
        boolean valorB = scanner.nextBoolean();
        if(valorA && valorB){
            System.out.println("Ambos são verdadeiros");
        } else if (!valorA && !valorB) {
            System.out.println("Ambos são falsos");
        }else{
            System.out.println("Os valores são diferentes, um é verdadeiro e o outro é falso.");
        }
        scanner.close();
    }
}
