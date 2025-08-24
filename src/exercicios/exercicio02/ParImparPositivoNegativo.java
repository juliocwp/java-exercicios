package com.juliocwp.exercicios.exercicio02;

import java.util.Scanner;

public class ParImparPositivoNegativo {
    //2 - Faça um algoritmo para receber um número qualquer e imprimir na tela se o número é par ou ímpar, positivo ou negativo.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira um número inteiro: ");
        int numero = scanner.nextInt();
        if(numero % 2 == 0){
            System.out.println("O numero é par.");
        }else{
            System.out.println("O numero é impar.");
        }
        System.out.println("-----------------");
        if(numero > 0){
            System.out.println("O numero é positivo.");
        }else if(numero < 0){
            System.out.println("O numero é negativo.");
        }else{
            System.out.println("O numero é neutro.");
        }
        scanner.close();
    }
}
