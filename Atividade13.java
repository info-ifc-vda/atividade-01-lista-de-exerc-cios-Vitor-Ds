//Faça um programa que dados 2 vetores inteiros de tamanhos 10 e 5, respectivamente,
//calcule e mostre 2 vetores resultantes:
//• no primeiro vetor resultante, cada elemento será composto pela soma de cada
//número par do primeiro vetor somado a todos os números do segundo vetor;
//• o segundo vetor resultante será composto pela quantidade de divisores que cada
//número ímpar do primeiro vetor tem no segundo vetor.

import java.util.Scanner;
import java.util.ArrayList;

public class Atividade13 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] vetor1 = new int[10];
        int[] vetor2 = new int[5];
        ArrayList<Integer> somaPares = new ArrayList<>();
        ArrayList<Integer> contagemDivisores = new ArrayList<>();

        // Leitura do primeiro vetor
        System.out.println("Digite 10 números inteiros para o primeiro vetor:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor1[i] = scan.nextInt();
        }

        // Leitura do segundo vetor
        System.out.println("Digite 5 números inteiros para o segundo vetor:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor2[i] = scan.nextInt();
        }

        // Calculando o primeiro vetor resultante (soma dos pares)
        for (int num : vetor1) {
            if (num % 2 == 0) { // Verifica se é par
                int soma = num;
                for (int n : vetor2) {
                    soma += n;
                }
                somaPares.add(soma);
            }
        }

        // Calculando o segundo vetor resultante (contagem de divisores dos ímpares)
        for (int num : vetor1) {
            if (num % 2 != 0) { // Verifica se é ímpar
                int countDivisores = 0;
                for (int n : vetor2) {
                    if (n != 0 && num % n == 0) { // Evita divisão por zero
                        countDivisores++;
                    }
                }
                contagemDivisores.add(countDivisores);
            }
        }

        // Imprimindo os resultados
        System.out.println("Primeiro vetor resultante (soma dos pares): " + somaPares);
        System.out.println("Segundo vetor resultante (contagem de divisores dos ímpares): " + contagemDivisores);

        scan.close();
    }
}
