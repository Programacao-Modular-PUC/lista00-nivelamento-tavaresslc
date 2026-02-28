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

        int[] prog = new int[readInt(
                sc, "Informe o numero de alunos matriculados em Programacao: "
        )];

        for (int i = 0; i < prog.length; i++) {
            prog[i] = readInt(sc, "Informe o numero de matricula do " + (i + 1) + "° aluno de Programacao: ");
        }

        int n = readInt(
                sc, "Informe o numero de alunos matriculados em Modelagem: "
        );

        int[] simul = new int[Math.max(prog.length, n)];
        int count = 0;

        for (int i = 0; i < n; i++) {
            int mat = readInt(
                    sc, "Informe o numero de matricula do " + (i + 1) + "° aluno de Modelagem: "
            );

            if (contains(prog, mat)) simul[count++] = mat;
        }

        System.out.println("Alunos que estao matriculados simultaneamente nas duas UCs:");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + simul[i]);
        }
    }

    public static boolean contains(int[] arr, int val) {
        for (int j : arr) {
            if (j == val) {
                return true;
            }
        }
        return false;
    }

    public static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                int x = sc.nextInt();

                if (x <= 0) {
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
