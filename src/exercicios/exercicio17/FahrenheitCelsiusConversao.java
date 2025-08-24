package com.juliocwp.exercicios.exercicio17;

import java.util.Scanner;

public class FahrenheitCelsiusConversao {
    //17 - Faça um algoritmo que leia uma temperatura em Fahrenheit e calcule a temperatura correspondente em grau Celsius. Imprima na tela as duas temperaturas.
    //Fórmula: C = (5 * ( F-32) / 9)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva a temperatura em fahrenheit: ");
        double temperaturaFahrenheit = scanner.nextDouble();
        double temperaturaConvertidaCelsius = (5 * (temperaturaFahrenheit - 32) / 9);

        System.out.printf("A temperatura convertida em Celsius é: %.1f ºC ",temperaturaConvertidaCelsius);
        scanner.close();
    }
}
