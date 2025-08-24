package com.juliocwp.exercicios.exercicio23;

import java.util.Scanner;

public class SalarioLiquido {
    //23 - Faça um algoritmo que efetue o cálculo do salário líquido de um professor. As informações fornecidas serão:
    //valor da hora aula, número de aulas lecionadas no mês e percentual de desconto do INSS. Imprima na tela o salário líquido final.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o valor da hora aula: ");
        double horaAula = scanner.nextDouble();
        System.out.println("Insira o numero de aulas lecionadas no mês:");
        int numeroAulasLecionadasMes = scanner.nextInt();
        System.out.println("Insira o percentual de desconto do INSS: ");
        double percentualDescontoINSS = scanner.nextInt();

        double salarioBruto = horaAula * numeroAulasLecionadasMes;
        double valorDescontoINSS = salarioBruto * (percentualDescontoINSS / 100);
        double salarioLiquido = salarioBruto - valorDescontoINSS;
        System.out.println("O seu salário líquido é: " + salarioLiquido + " R$");
        scanner.close();
    }
}
