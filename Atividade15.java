//Faça um programa que preencha uma matriz 7x7 de números inteiros e crie dois vetores
//com sete posições cada um que contenham, respectivamente, o maior elemento de
//cada uma das linhas e o menor elemento de cada uma das colunas. Escreva a matriz
//e os dois vetores gerados.

import java.util.Scanner;

public class Atividade15 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[][] matriz = new int[7][7];
        int[] maioresLinhas = new int[7];
        int[] menoresColunas = new int[7];

        // Inicializa o vetor de menores colunas com um valor alto
        for (int j = 0; j < 7; j++) {
            menoresColunas[j] = Integer.MAX_VALUE;
        }

        // Preenchendo a matriz e calculando maiores das linhas e menores das colunas
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print("Digite o elemento da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scan.nextInt();

                // Atualiza o maior elemento da linha
                if (j == 0 || matriz[i][j] > maioresLinhas[i]) {
                    maioresLinhas[i] = matriz[i][j];
                }

                // Atualiza o menor elemento da coluna
                if (matriz[i][j] < menoresColunas[j]) {
                    menoresColunas[j] = matriz[i][j];
                }
            }
        }
        // Imprimindo a matriz
        System.out.println("\nMatriz 7x7:");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        // Imprimindo o vetor dos maiores elementos de cada linha
        System.out.println("\nVetor dos maiores elementos de cada linha:");
        for (int i = 0; i < 7; i++) {
            System.out.print(maioresLinhas[i] + " ");
        }
        System.out.println();
        // Imprimindo o vetor dos menores elementos de cada coluna
        System.out.println("\nVetor dos menores elementos de cada coluna:");
        for (int j = 0; j < 7; j++) {
            System.out.print(menoresColunas[j] + " ");
        }   
        System.out.println();
        scan.close();
    }

}