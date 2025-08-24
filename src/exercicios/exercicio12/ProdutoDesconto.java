package com.juliocwp.exercicios.exercicio12;

import java.util.Scanner;

public class ProdutoDesconto {
    //  12 - Faça um algoritmo que leia o valor de um produto e determine o valor que deve ser pago, conforme a escolha da forma de pagamento
    // pelo comprador e imprima na tela o valor final do produto a ser pago. Utilize os códigos da tabela de condições de pagamento para efetuar o cálculo adequado.
    // Tabela de Código de Condições de Pagamento
    // 1 - À Vista em Dinheiro ou Pix, recebe 15% de desconto
    // 2 - À Vista no cartão de crédito, recebe 10% de desconto
    // 3 - Parcelado no cartão em duas vezes, preço normal do produto sem juros
    // 4 - Parcelado no cartão em três vezes ou mais, preço normal do produto mais juros de 10%
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o valor do produto: ");
        double valorProduto = scanner.nextDouble();
        System.out.println("Escolha o método de pagamento:");
        System.out.println("1 - À Vista em Dinheiro ou Pix ");
        System.out.println("2 - À Vista no cartão de crédito ");
        System.out.println("3 - Parcelado no cartão em duas vezes");
        System.out.println("4 - Parcelado no cartão em três vezes ou mais");
        int metodoPagamento = scanner.nextInt();
        switch (metodoPagamento){
            case 1:
                valorProduto = valorProduto * 0.85;
                break;
            case 2:
                valorProduto = valorProduto * 0.90;
                break;
            case 3:
                break;
            case 4:
                valorProduto = valorProduto * 1.10;
                break;
            default:
                System.out.println("Insira um número válido para o método de pagamento.");
                System.exit(0);
        }
        System.out.printf("O valor que você deve pagar é: R$ %.2f%n", valorProduto);
        scanner.close();
    }
}
