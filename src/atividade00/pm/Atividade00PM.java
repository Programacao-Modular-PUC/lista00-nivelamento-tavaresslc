/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade00.pm;

import java.util.Scanner;

/**
 *
 * @author glbra
 */
public class Atividade00PM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] val = new double[10];
        int[] vendas = new int[10];

        System.out.println("Informe o valor e a quantidade vendida de cada objeto");
        for (int i = 0; i < val.length; i++) {
            val[i] = readDouble(sc, "Digite o preco do " + (i + 1) + "° objeto: R$ ");
            vendas[i] = readInt(sc, "Digite a quantidade vendida do " + (i + 1) + "° objeto: ");
        }

        double valGeral = 0.0;
        int maisVendas = 0;

        for (int i = 0; i < val.length; i++) {
            System.out.println("Quantidade vendida do " + (i + 1) + "° objeto: " + vendas[i] + " unidades");
            System.out.println("Valor unitario do " + (i + 1) + "° objeto: R$ " + String.format("%.2f", val[i]).replace(".", ","));

            double valTotal = val[i] * vendas[i];

            System.out.println("Valor total do " + (i + 1) + "° objeto: R$ " + String.format("%.2f", valTotal).replace(".", ","));

            valGeral += valTotal;

            if (vendas[maisVendas] < vendas[i]) maisVendas = i;
        }

        System.out.println("Valor geral: R$ " + String.format("%.2f", valGeral).replace(".", ","));
        System.out.println("Valor da comissao: R$ " + String.format("%.2f", valGeral * 0.05).replace(".", ","));
        System.out.println("Objeto mais vendido: Valor R$ " + String.format("%.2f", val[maisVendas]).replace(".", ",") + ", Posicao " + (maisVendas + 1));
    }

    public static double readDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(sc.next().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um numero decimal valido.");
            }
        }
    }

    public static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                int x = sc.nextInt();

                if (x < 0) {
                    System.out.println("Valor invalido! Digite um numero inteiro positivo.");
                } else {
                    return x;
                }
            } else {
                System.out.println("Valor invalido! Digite um numero inteiro.");
                sc.next();
            }
        }
    }
}
