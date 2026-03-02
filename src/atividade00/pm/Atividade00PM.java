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

        int[] v = new int[6];
        System.out.println("Digite 6 numeros inteiros:");
        for (int i = 0; i < v.length; i++) {
            v[i] = readInt(sc, "v["+ i +"] = ");
        }

        int sumPares = 0;
        System.out.println("Os numeros pares sao:");
        for (int i = 0; i < v.length; i++) {
            if (v[i] % 2 == 0) {
                System.out.println("numero " + v[i] + " na posicao " + (i + 1));
                sumPares += v[i];
            }
        }
        System.out.println("Soma dos pares = " + sumPares);

        int countImpares = 0;
        System.out.println("Os numeros impares sao:");
        for (int i = 0; i < v.length; i++) {
            if (v[i] % 2 == 1) {
                System.out.println("numero " + v[i] + " na posicao " + (i + 1));
                countImpares++;
            }
        }
        System.out.println("Quantidade de impares = " + countImpares);
    }

    public static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println("Valor invalido! Digite um numero inteiro.");
                sc.next();
            }
        }
    }
}
