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

        String[] meses = {
                "janeiro", "fevereiro", "marco", "abril",
                "maio", "junho", "julho", "agosto",
                "setembro", "outubro", "novembro", "dezembro"
        };

        int[] temp = new int[12];

        int menor = 0;
        int maior = 0;

        for (int i = 0; i < 12; i++) {
            temp[i] = readInt(sc, (i + 1) + " - " + meses[i] + ": ");

            if (temp[i] < temp[menor]) {
                menor = i;
            }

            if (temp[i] > temp[maior]) {
                maior = i;
            }
        }

        System.out.println("Maior temperatura: " + temp[maior] +
                "°C em " + meses[maior]);

        System.out.println("Menor temperatura: " + temp[menor] +
                "°C em " + meses[menor]);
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
