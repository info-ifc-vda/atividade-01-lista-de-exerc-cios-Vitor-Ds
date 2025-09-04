//Faça um programa que receba dez números inteiros e mostre a quantidade de números
//primos dentre os número que foram digitados.

import java.util.Scanner;

public class Atividade10 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int countPrimos = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
            int numero = scan.nextInt();

            if (Primo(numero)) {
                countPrimos++;
            }
        }

        System.out.println("Quantidade de números primos digitados: " + countPrimos);
        scan.close();
    }

    // Função para verificar se um número é primo
    public static boolean Primo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

