package com.juliocwp.exercicios.exercicio16;

import java.util.Scanner;

public class TresLadosTriangulo {
    //    Faça um algoritmo que leia três valores que representam os três lados de um triângulo e verifique se são válidos, determine se o triângulo é
    //    equilátero, isósceles ou escaleno.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira três valores para determinar o triangulo");
        System.out.println("valor 1: ");
        double valor1 = scanner.nextDouble();
        System.out.println("valor 2: ");
        double valor2 = scanner.nextDouble();
        System.out.println("valor 3: ");
        double valor3 = scanner.nextDouble();

        if (valor1 + valor2 > valor3 && valor1 + valor3 > valor2 && valor2 + valor3 > valor1) {
            System.out.println("O triangulo é válido.");
            if (valor1 == valor2 && valor2 == valor3 && valor1 == valor3) {
                System.out.println("O triangulo é equilátero.");
            } else if (valor1 == valor2 || valor2 == valor3 || valor1 == valor3) {
                System.out.println("O triangulo é isósceles.");
            } else {
                System.out.println("O triangulo é escaleno.");
            }
        } else {
            System.out.println("O triangulo não é válido");
        }
        scanner.close();
    }
}
