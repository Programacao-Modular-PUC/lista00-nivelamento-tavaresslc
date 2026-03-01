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

        int n = readInt(sc, "Informe o tamanho do vetor X: ", true);
        int m = readInt(sc, "Informe o tamanho do vetor Y: ", true);

        int[] z = new int[n + m];

        System.out.println("Informe os valores do vetor X:");
        for (int i = 0; i < n; i++) {
            z[i] = readInt(sc, "X[" + i + "] = ", false);
        }

        int count = n;

        System.out.println("Informe os valores do vetor Y:");
        for (int i = 0; i < m; i++) {
            int val = readInt(sc, "Y[" + i + "] = ", false);

            if (!contains(z, val)) z[count++] = val;
        }

        System.out.print("Z = [");
        for (int i = 0; i < count - 1; i++) System.out.print(z[i] + ", ");
        System.out.print(z[count - 1] + "]");
    }

    public static boolean contains(int[] arr, int val) {
        for (int j : arr) {
            if (j == val) {
                return true;
            }
        }
        return false;
    }

    public static int readInt(Scanner sc, String message, boolean condition) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                int x = sc.nextInt();

                if (condition && x <= 0) {
                    System.out.println("Valor invalido! Digite um numero inteiro positivo maior que 0.");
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
