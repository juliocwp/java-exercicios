package com.juliocwp.exercicios.exercicio21;

import java.util.Random;

public class ValorAleatorioUmACem {
    //21 - Faça um algoritmo que mostre um valor aleatório entre 0 e 100.
    public static void main(String[] args) {
        Random random = new Random();
        int numeroAleatorio = random.nextInt(101);
        System.out.println("Valor Aleatório de 1 a 100: ");
        System.out.println(numeroAleatorio);
    }
}
