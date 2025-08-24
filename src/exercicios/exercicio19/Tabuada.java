package com.juliocwp.exercicios.exercicio19;

public class Tabuada {
    //19 - Faça um algoritmo que imprima na tela a tabuada de 1 até 10.
    public static void main(String[] args) {
        for (int numeroTabuada = 1; numeroTabuada <= 10; numeroTabuada++) {
            System.out.println("Tabuada do " + numeroTabuada + ":");
            for (int multiplicador = 1; multiplicador <= 10 ; multiplicador++) {
                int resultado = numeroTabuada * multiplicador;
                System.out.println(numeroTabuada + " x " + multiplicador + " = " + resultado);
            }
            System.out.println();
        }
    }
}
