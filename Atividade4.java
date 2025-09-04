//Faça um programa que receba
//• O código do produto comprado;
//• A quantidade comprada do produto
//Calcule e mostre:
//• O preço unitário do produto comprado, seguindo a Tabela I;
//• O preço total da nota;
//• O valor do desconto, seguindo a Tabela II e aplicado sobre o preço total da nota;
//• O preço final da nota depois do desconto.

public class Atividade4 {
    public static void main(String[] args){
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int codigoProduto = 0;
        int quantidadeComprada = 0;
        double precoUnitario = 0;
        double precoTotal = 0;
        double valorDesconto = 0;
        double precoFinal = 0;

        //Simulando a entrada de dados
        System.out.print("Digite o código do produto comprado: ");
        codigoProduto = scanner.nextInt();
        System.out.print("Digite a quantidade comprada do produto: ");
        quantidadeComprada = scanner.nextInt();

        //Definindo o preço unitário com base no código do produto
        if (codigoProduto >= 1 && codigoProduto <= 10) {
            precoUnitario = 10.0;
        } else if (codigoProduto >= 11 && codigoProduto <= 20) {
            precoUnitario = 15.0;
        } else if (codigoProduto >= 21 && codigoProduto <= 30) {
            precoUnitario = 20.0;
        } else if (codigoProduto >= 31 && codigoProduto <= 40) {
            precoUnitario = 40.0;
        } else {
            System.out.println("Código de produto inválido.");
            return;
        }
        //Calculando o preço total
        precoTotal = precoUnitario * quantidadeComprada;

        //Definindo o valor do desconto com base no preço total
        if (precoTotal <= 250) {
            valorDesconto = precoTotal * 0.05;
        } else if (precoTotal > 250 && precoTotal <= 500) {
            valorDesconto = precoTotal * 0.10;
        } else if (precoTotal > 500) {
            valorDesconto = precoTotal * 0.15;
        }
        //Calculando o preço final
        precoFinal = precoTotal - valorDesconto;

        //Mostrando os resultados
        System.out.printf("Preço unitário do produto: R$ %.2f%n", precoUnitario);
        System.out.printf("Preço total da nota: R$ %.2f%n", precoTotal);
        System.out.printf("Valor do desconto: R$ %.2f%n", valorDesconto);
        System.out.printf("Preço final da nota depois do desconto: R$ %.2f%n", precoFinal); 
        scanner.close();
    }
}