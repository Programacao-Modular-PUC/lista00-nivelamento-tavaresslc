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

        int x;
        do {
            System.out.print("Digite um numero inteiro maior ou igual a zero: ");
            x = sc.nextInt();
            if (x < 0) System.out.println("Numero invalido!");
        } while (x < 0);

        System.out.print(x + "! = ");

        if (x == 0 || x == 1) System.out.println("1");
        else {
            int fatorial = 1;

            for (int i = x; i > 1; i--) {
                System.out.print(i + " * ");
                fatorial *= i;
            }

            System.out.print("1 = " + fatorial);
        }
    }
    
}
