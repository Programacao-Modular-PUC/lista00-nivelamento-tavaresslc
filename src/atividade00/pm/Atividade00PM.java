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

        int maiorIdade = -1;
        int menorIdade = -1;
        int countCondicao = 0;

        int count = 1;

        int sexo, cor_olho, cor_cabelo;
        int idade = readInt(sc, "Digite a idade do " + count + "° habitante: ", 0);
        while (idade >= 0) {
            sexo = readInt(sc, "Digite qual o sexo do " + count + "° habitante (1 - Masculino, 2 - Feminino): ", 2);
            cor_olho = readInt(sc, "Digite a cor dos olhos do " + count + "° habitante (1 - Azuis, 2 - Verdes, 3 - Castanhos): ", 3);
            cor_cabelo = readInt(sc, "Digite a cor dos cabelos do " + count + "° habitante (1 - Louros, 2 - Castanhos, 3 - Pretos): ", 3);

            count++;

            if (maiorIdade == -1) {
                maiorIdade = idade;
                menorIdade = idade;
            } else if (maiorIdade < idade) {
                maiorIdade = idade;
            } else if (menorIdade > idade) {
                menorIdade = idade;
            }

            if (sexo == 2 && idade >= 18 && idade <= 35 && cor_olho == 2 && cor_cabelo == 1) countCondicao++;
            idade = readInt(sc, "Digite a idade do " + count + "° habitante: ", 0);
        }

        System.out.println("A maior idade entre os habitantes e' " + maiorIdade);
        System.out.println("A menor idade entre os habitantes e' " + menorIdade);
        System.out.println("O numero de habitantes que seguem as condicoes e' " + countCondicao);
    }

    public static int readInt(Scanner sc, String message, int condition) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                int x = sc.nextInt();

                if (condition != 0 && (x <= 0 || x > condition)) {
                    System.out.println("Valor invalido! Digite um dos numeros informados.");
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
