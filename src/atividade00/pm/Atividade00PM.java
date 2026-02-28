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

        int[] xyz = new int[3];

        for (int i = 0; i < xyz.length; i++) {
            xyz[i] = readInt(sc, "Digite o " + (i + 1) + "° numero inteiro: ");
        }

        int lowLim = Math.min(xyz[1], xyz[2]);
        int uppLim = Math.max(xyz[1], xyz[2]);

        boolean inside = xyz[0] >= lowLim && xyz[0] <= uppLim;

        System.out.println("O maior numero e' " + (Math.max(xyz[0], uppLim)));
        System.out.println("O menor numero e' " + (Math.min(xyz[0], lowLim)));

        System.out.println(
                xyz[0] + (inside ? "" : " nao") +
                        " esta dentro do intervalo [" + lowLim + ", " + uppLim + "]"
        );

        System.out.println(
                xyz[0] + (!inside ? "" : " nao") +
                        " esta fora do intervalo [" + lowLim + ", " + uppLim + "]"
        );

        if (xyz[1] != 0) {
            System.out.println(
                    xyz[0] + (xyz[0] % xyz[1] != 0 ? " nao" : "") +
                            " e' divisivel por " + xyz[1]
            );
        } else {
            System.out.println(
                    "Nao e possivel realizar a divisao de " + xyz[0] + " por " + xyz[1] +
                            ", pois a divisao por zero nao e definida na matematica."
            );
        }

        if (xyz[2] != 0) {
            System.out.println(
                    xyz[0] + (xyz[0] % xyz[2] != 0 ? " nao" : "") +
                            " e' divisivel por " + xyz[2]
            );
        } else {
            System.out.println(
                    "Nao e possivel realizar a divisao de " + xyz[0] + " por " + xyz[2] +
                            ", pois a divisao por zero nao e definida na matematica."
            );
        }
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
