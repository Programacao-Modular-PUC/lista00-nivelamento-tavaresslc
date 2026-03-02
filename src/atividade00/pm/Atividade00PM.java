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
        double[][] val = new double[12][4];
        double[] totalSemana = new double[4];
        double[] totalMes = new double[12];
        double totalAno = 0.0;

        for (int i = 0; i < val.length; i++) {
            for (int j = 0; j < val[i].length; j++) {
                val[i][j] = readDouble(sc, "Informe o valor das vendas da " + (j + 1) + "° semana do mes de " + meses[i] + ": R$ ");
                totalSemana[j] += val[i][j];
                totalMes[i] += val[i][j];
                totalAno += val[i][j];
            }
        }

        for (int j = 0; j < totalSemana.length; j++) {
            System.out.println("Total da" + (j + 1) + "° semana no ano: R$ "
                    + String.format("%.2f", totalSemana[j]).replace(".", ","));
        }

        for (int i = 0; i < totalMes.length; i++) {
            System.out.println("Total em" + meses[i] + ": R$ " + String.format("%.2f", totalMes[i]).replace(".", ","));
        }

        System.out.println("Total no ano: R$ " + String.format("%.2f", totalAno).replace(".", ","));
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
}
