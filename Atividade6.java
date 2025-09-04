import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Insira o número: ");
        int num = scanner.nextInt();

        int res = 1; 

        while (num >= 1) {
            res *= num; 
            num--;      
        }

        System.out.println("O fatorial é: " + res);

        scanner.close();
    }
}

