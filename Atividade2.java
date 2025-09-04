//Sabe-se que o quilowatt de energia custa 1% do salário mínimo. Faça um programa
//que recebe o valor do salário mínimo e a quantidade de quilowatts consumida por uma
//residência, calcule e mostre:
//• o valor de cada quilowatt;
//• o valor a ser pago por essa residência;

public class Atividade2 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("insira o valor do salario minimo:");
        double salarioMinimo = scanner.nextDouble();
        double valorQuilowatt = salarioMinimo * 0.01;
        System.out.println("O valor do quilowatt é: " + valorQuilowatt);

        System.out.println("Insira o valor de qulowatts consumidos: ");
        double quilowattsConsumidos = scanner.nextDouble();
        double valorPagar = quilowattsConsumidos * valorQuilowatt;
        System.out.println("O valor a ser pago é: "+ valorPagar);

        scanner.close();
    }

}
