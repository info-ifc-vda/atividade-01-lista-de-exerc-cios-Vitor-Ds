//Faça um programa que simule um controle bancário. Para tanto, devem ser lidos os
//códigos de dez contas e seus respectivos saldos. Os códigos devem ser armazenados
//em um vetor de números inteiros (não pode haver mais de uma conta com o mesmo
//código) e os saldos devem ser armazenados em um vetor de números reais. O saldo
//deverá ser cadastrado na mesma posição do código. Por exemplo, se a conta 504 foi
//armazenada na quinta posição do vetor de códigos, seu saldo deverá ficar na quinta
//posição do vetor de saldos. Depois de fazer a leitura dos valores, deverá aparecer o
//seguinte menu na tela:
//• Efetuar depósito
//• Efetuar saque
//• Consultar o ativo bancário (soma de todos os saldos)
//• Finalizar programa
//Obs.1: ao depositar, deve-se solicitar o valor e o código da conta a receber o depósito.
//Obs.2: para sacar, a mesma coisa. Também, deve-se verificar se tem saldo suficiente
//ara o saque.

import java.util.Scanner;

public class Atividade14 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] codigos = new int[10];
        double[] saldos = new double[10];

        // Leitura dos códigos e saldos
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o código da conta " + (i + 1) + ": ");
            int codigo;
            while (true) {
                codigo = scan.nextInt();
                if (!contidoEm(codigo, codigos, i)) {
                    break;
                }
                System.out.print("Código já existe. Digite outro código: ");
            }
            codigos[i] = codigo;

            System.out.print("Digite o saldo da conta " + (i + 1) + ": ");
            saldos[i] = scan.nextDouble();
        }

        // Menu de operações
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Efetuar depósito");
            System.out.println("2. Efetuar saque");
            System.out.println("3. Consultar o ativo bancário");
            System.out.println("4. Finalizar programa");
            System.out.print("Escolha uma opção: ");
            int opcao = scan.nextInt();

            if (opcao == 1) {
                System.out.print("Digite o código da conta para depósito: ");
                int codigoDeposito = scan.nextInt();
                int indexDeposito = indiceConta(codigoDeposito, codigos);
                if (indexDeposito != -1) {
                    System.out.print("Digite o valor do depósito: ");
                    double valorDeposito = scan.nextDouble();
                    if (valorDeposito > 0) {
                        saldos[indexDeposito] += valorDeposito;
                        System.out.println("Depósito realizado com sucesso.");
                    } else {
                        System.out.println("Valor de depósito inválido.");
                    }
                } else {
                    System.out.println("Conta não encontrada.");
                }
            } else if (opcao == 2) {
                System.out.print("Digite o código da conta para saque: ");
                int codigoSaque = scan.nextInt();
                int indexSaque = indiceConta(codigoSaque, codigos);
                if (indexSaque != -1) {
                    System.out.print("Digite o valor do saque: ");
                    double valorSaque = scan.nextDouble();
                    if (valorSaque > 0 && valorSaque <= saldos[indexSaque]) {
                        saldos[indexSaque] -= valorSaque;
                        System.out.println("Saque realizado com sucesso.");
                    } else {
                        System.out.println("Saldo insuficiente ou valor inválido.");
                    }
                } else {
                    System.out.println("Conta não encontrada.");
                }
            } else if (opcao == 3) {
                double ativoBancario = 0;
                for (double saldo : saldos) {
                    ativoBancario += saldo;
                }
                System.out.printf("Ativo bancário total: R$ %.2f%n", ativoBancario);
            } else if (opcao == 4) {
                System.out.println("Finalizando programa.");
                break;
                        } else {
                            System.out.println("Opção inválida. Tente novamente.");
                        }
                    } 
            
                } 
            
                
                public static boolean contidoEm(int codigo, int[] codigos, int ateIndice) {
                    for (int i = 0; i < ateIndice; i++) {
                        if (codigos[i] == codigo) {
                            return true;
                        }
                    }
                    return false;
                }
            
                
                public static int indiceConta(int codigo, int[] codigos) {
                    for (int i = 0; i < codigos.length; i++) {
                        if (codigos[i] == codigo) {
                            return i;
                        }
                    }
                    return -1;
                }
            
            }
            