package com.juliocwp.exercicios.exercicio24;

import java.util.Scanner;

public class exercicio24 {
    //24 - Faça um algoritmo que calcule a quantidade de litros de combustível gastos em uma viagem, sabendo que o carro faz 12km com um litro.
    //Deve-se fornecer ao usuário o tempo que será gasto na viagem a sua velocidade média, distância percorrida e a quantidade de litros utilizados para fazer a viagem.
    //Fórmula: distância = tempo x velocidade.
    //litros usados = distância / 12.
    public static void main(String[] args) {
        System.out.println("Insira o tempo da viagem (em horas): ");
        Scanner scanner = new Scanner(System.in);
        double tempoViagem = scanner.nextDouble();
        System.out.println("Insira a velocidade média da viagem: ");
        double velocidadeMedia = scanner.nextDouble();
        double distanciaPercorrida = tempoViagem * velocidadeMedia;
        double litrosGastos = distanciaPercorrida / 12.0;

        System.out.println("distanciaPercorrida: " + distanciaPercorrida +" km");
        System.out.printf("Litros de combustível gastos: %.2f", litrosGastos);
        scanner.close();

    }
}
