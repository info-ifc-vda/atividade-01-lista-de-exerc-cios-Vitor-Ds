//Faça uma calculadora de troco, baseado nas cédulas da nossa moeda.

import java.util.Scanner;

public class Atividade8 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o valor total da compra: ");
        double valorCompra = scan.nextDouble();

        System.out.print("Digite o valor pago pelo cliente: ");
        double valorPago = scan.nextDouble();

        if (valorPago < valorCompra) {
            System.out.println("Valor pago insuficiente.");
        } else {
            double troco = valorPago - valorCompra;
            System.out.printf("O troco a ser devolvido é: R$ %.2f%n", troco);
            calcularCedulas(troco);
        }

        scan.close();
    }

    // Função para calcular a quantidade de cédulas necessárias para o troco
    public static void calcularCedulas(double troco) {
        int[] cedulas = {100, 50, 20, 10, 5, 2, 1};
        int[] quantidadeCedulas = new int[cedulas.length];

        int trocoInteiro = (int) Math.round(troco); // Arredonda para o inteiro mais próximo

        for (int i = 0; i < cedulas.length; i++) {
            if (trocoInteiro >= cedulas[i]) {
                quantidadeCedulas[i] = trocoInteiro / cedulas[i];
                trocoInteiro %= cedulas[i];
            }
        }

        System.out.println("Cédulas necessárias para o troco:");
        for (int i = 0; i < cedulas.length; i++) {
            if (quantidadeCedulas[i] > 0) {
                System.out.println(quantidadeCedulas[i] + " cédula(s) de R$ " + cedulas[i]);
            }
        }
    }
}