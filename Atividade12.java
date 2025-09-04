//Faça um programa que, dados 2 vetores com 10 números inteiros cada, gere e imprima
//um vetor dos números não comuns aos vetores

import java.util.Scanner;
import java.util.ArrayList;

public class Atividade12 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] vetor1 = new int[10];
        int[] vetor2 = new int[10];
        ArrayList<Integer> naoComuns = new ArrayList<>();

        // Leitura do primeiro vetor
        System.out.println("Digite 10 números inteiros para o primeiro vetor:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor1[i] = scan.nextInt();
        }

        // Leitura do segundo vetor
        System.out.println("Digite 10 números inteiros para o segundo vetor:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor2[i] = scan.nextInt();
        }

        // Encontrando números não comuns
        for (int num : vetor1) {
            if (!contidoEm(num, vetor2)) {
                naoComuns.add(num);
            }
        }

        for (int num : vetor2) {
            if (!contidoEm(num, vetor1)) {
                naoComuns.add(num);
            }
        }

        // Imprimindo os números não comuns
        System.out.println("Números não comuns aos dois vetores:");
        for (int num : naoComuns) {
            System.out.print(num + " ");
        }
        
        scan.close();
    }

    // Função para verificar se um número está contido em um vetor
    public static boolean contidoEm(int num, int[] vetor) {
        for (int n : vetor) {
            if (n == num) {
                return true;
            }
        }
        return false;
    }
}