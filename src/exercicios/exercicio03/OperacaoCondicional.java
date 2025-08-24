package com.juliocwp.exercicios.exercicio03;

import java.util.Scanner;

public class OperacaoCondicional {
    // 3 - Faça um algoritmo que leia dois valores inteiros A e B, se os valores de A e B forem iguais, deverá somar os dois valores,
    // caso contrário devera multiplicar A por B. Ao final de qualquer um dos cálculos deve-se atribuir o resultado a uma variável C e imprimir seu valor na tela.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o primeiro número inteiro: ");
        int a = scanner.nextInt();
        System.out.println("Insira o segundo número inteiro: ");
        int b = scanner.nextInt();
        int c;
        if(a == b){
            c = a + b;
            System.out.println("Os numeros são iguais, a soma é: "+c);
        }else{
            c = a * b;
            System.out.println("Os números são diferentes, a multiplicação é: "+c);
        }
        scanner.close();
    }
}
