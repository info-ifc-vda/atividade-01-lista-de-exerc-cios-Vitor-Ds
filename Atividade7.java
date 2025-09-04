import java.util.Scanner;

public class Atividade7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = scan.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = scan.nextInt();

        int inicio = Math.min(num1, num2);
        int fim = Math.max(num1, num2);

        for (int i = inicio; i <= fim; i++) {
            System.out.println("O fatorial de " + i + " é: " + calcularFatorial(i));
        }

        scan.close();
    }

    // Função para calcular o fatorial
    public static int calcularFatorial(int n) {
        int fatorial = 1;
        for (int j = 1; j <= n; j++) {
            fatorial *= j;
        }
        return fatorial;
    }
}