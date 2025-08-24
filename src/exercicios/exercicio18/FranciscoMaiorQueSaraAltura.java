package com.juliocwp.exercicios.exercicio18;

public class FranciscoMaiorQueSaraAltura {
    //18 - Francisco tem 1,50m e cresce 2 centímetros por ano, enquanto Sara tem 1,10m e cresce 3 centímetros por ano.
    //Faça um algoritmo que calcule e imprima na tela em quantos anos serão necessários para que sara seja maior que Francisco.
    public static void main(String[] args) {
        double alturaFrancisco = 150;
        double alturaSara = 110;

        int anos = 0;

        while (alturaSara <= alturaFrancisco) {
            alturaFrancisco += 2;
            alturaSara += 3;
            anos++;
        }

        System.out.println("Sara será maior que francisco em " + anos + " anos.");
    }
}
