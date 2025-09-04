//Leia os 03 ângulos e os 03 lados de um triângulo, e classifique-o como: retângulo,
//obtusângulo ou acutângulo; e equilátero, escaleno ou isósceles.

public class Atividade3 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Insira os 3 ângulos do triângulo:");
        int angulo1 = scanner.nextInt();
        int angulo2 = scanner.nextInt();
        int angulo3 = scanner.nextInt();

        System.out.println("Insira os 3 lados do triângulo:");
        double lado1 = scanner.nextDouble();
        double lado2 = scanner.nextDouble();
        double lado3 = scanner.nextDouble();

        // Classificação por ângulos
        if (angulo1 + angulo2 + angulo3 != 180) {
            System.out.println("Os ângulos não formam um triângulo válido.");
        } else {
            if (angulo1 == 90 || angulo2 == 90 || angulo3 == 90) {
                System.out.println("O triângulo é retângulo.");
            } else if (angulo1 > 90 || angulo2 > 90 || angulo3 > 90) {
                System.out.println("O triângulo é obtusângulo.");
            } else {
                System.out.println("O triângulo é acutângulo.");
            }
        }

        // Classificação por lados
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            System.out.println("Os lados devem ser maiores que zero.");
        } else if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("O triângulo é equilátero.");
        } else if (lado1 != lado2 && lado2 != lado3 && lado1 != lado3) {
            System.out.println("O triângulo é escaleno.");
        } else {
            System.out.println("O triângulo é isósceles.");
        }

        scanner.close();
    }
}