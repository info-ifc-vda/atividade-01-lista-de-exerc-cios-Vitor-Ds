//Faça um programa que leia um conjunto não determinado de valores, um de cada vez, e
//escreva uma tabela com cabeçalho, que deve ser repetido a cada vinte linhas. A tabela
//deverá conter o valor lido, seu cubo e sua raiz quadrada. Finalize quando a entrada for
//um número negativo ou 0.

import java.util.Scanner;

public class Atividade11 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int count = 0;

        System.out.printf("%-10s %-10s %-10s%n", "Valor", "Cubo", "Raiz");
        System.out.println("------------------------------");

        while (true) {
            System.out.print("Digite um número (negativo ou 0 para sair): ");
            double valor = scan.nextDouble();

            if (valor <= 0) {
                break;
            }

            double cubo = Math.pow(valor, 3);
            double raiz = Math.sqrt(valor);

            System.out.printf("%-10.2f %-10.2f %-10.2f%n", valor, cubo, raiz);
            count++;

            if (count % 20 == 0) {
                System.out.printf("%-10s %-10s %-10s%n", "Valor", "Cubo", "Raiz");
                System.out.println("------------------------------");
            }
        }

        scan.close();
    }
}