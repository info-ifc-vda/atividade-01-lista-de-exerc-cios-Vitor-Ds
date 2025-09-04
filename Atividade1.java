//Faça um programa que recebe o número de horas trabalhadas, e o valor da hora trabalhada. Calcule e mostre o salário a receber seguindo estas regras:
//• o salário bruto equivale ao número de horas trabalhadas multiplicado pelo valor da
//hora trabalhada;
//• o imposto equivale a 30% do salário bruto;
//• o salário a receber equivale ao salário bruto menos o imposto

//bonus(não incluido na Atividade) Funcionario deve receber hora Extra (se ele tiver)
public class Atividade1 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Insira o número de horas trabalhadas:");
        double horas = scanner.nextDouble();

        System.out.println("Insira o valor da hora trabalhada:");
        double valor = scanner.nextDouble();

        double salarioBruto = horas * valor;
        double imposto = salarioBruto * 0.3;
        double salarioReceber = salarioBruto - imposto;
        System.out.println("O salário do funcionário: " + salarioReceber);

        // bônus: hora extra
        System.out.println("Insira o número de horas extras (0 se não tiver):");
        int horasExtras = scanner.nextInt();
        if (horasExtras > 0) {
            double salarioBrutoComExtra = (horas + horasExtras) * valor;
            double impostoComExtra = salarioBrutoComExtra * 0.3;
            double salarioReceberComExtra = salarioBrutoComExtra - impostoComExtra;
            System.out.println("O salário do funcionário com hora extra é: " + salarioReceberComExtra);
        }

        scanner.close();
    }
}