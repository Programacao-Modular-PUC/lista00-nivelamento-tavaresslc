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

        char[] gabarito = new char[8];
        int[][] alunos = new int[10][2];
        int count = 0;

        char[] condition = {'a', 'b', 'c', 'd', 'e'};

        System.out.println("Informe o gabarito da prova");
        for (int i = 0; i < gabarito.length; i++) {
            gabarito[i] =  readChar(sc, "Questao " + (i + 1) + ". (a) (b) (c) (d) (e): ", condition);
        }

        for (int i = 0; i < alunos.length; i++) {
            alunos[i][0] = readInt(sc, "Informe o numero do " + (i + 1) + "° aluno: ");

            System.out.println("Informe qual alternativa o aluno " + alunos[i][0] + " assinalou em cada questao");
            for (int j = 0; j < gabarito.length; j++) {
                if (gabarito[j] == readChar(sc, "Questao " + (j + 1) + ". (a) (b) (c) (d) (e): ", condition)) {
                    alunos[i][1]++;
                }
            }
        }

        for (int i = 0; i < alunos.length; i++) {
            System.out.println((i + 1) + ". Numero: " + alunos[i][0] + " Nota: " + alunos[i][1]);
            if (alunos[i][1] >= 6) count++;
        }

        System.out.println("Porcentagem de aprovacao: " + (count * 10) + "%");
    }

    public static boolean contains(char[] arr, int val) {
        for (int j : arr) {
            if (j == val) {
                return true;
            }
        }
        return false;
    }

    public static char readChar(Scanner sc, String message, char[] condition) {
        while (true) {
            System.out.print(message);

            if (sc.hasNext()) {
                String str = sc.next();

                if (str.length() != 1) {
                    System.out.println("Valor invalido! Digite um caractere valido.");
                } else {
                    char c = str.charAt(0);

                    if (contains(condition, c)) {
                        return c;
                    } else {
                        System.out.println("Valor invalido! Digite um caractere valido.");
                    }
                }
            } else {
                System.out.println("Valor invalido! Digite um caractere valido.");
                sc.next();
            }
        }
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
