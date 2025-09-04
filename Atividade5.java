//Em um campeonato de futebol existem cinco times e cada um possui 11 jogadores.
//Faça um programa que receba a idade, o peso e a altura de cada um dos jogadores,
//calcule e mostre:
// a quantidade de jogadores com idade inferior a 18 anos;
//a média das idades dos jogadores de cada time;
// a média das alturas de todos os jogadores do campeonato;
// a porcentagem de jogadores com mais de 80kg entre todos os jogadores do campeonato.

public class Atividade5 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        final int NUM_TIMES = 5;
        final int JOGADORES_POR_TIME = 11;
        final int TOTAL_JOGADORES = NUM_TIMES * JOGADORES_POR_TIME;

        int jogadoresMenores18 = 0;
        int somaIdadesTimes[] = new int[NUM_TIMES];
        double somaAlturas = 0;
        int jogadoresMais80kg = 0;

        for (int time = 0; time < NUM_TIMES; time++) {
            for (int jogador = 0; jogador < JOGADORES_POR_TIME; jogador++) {
                System.out.printf("Digite a idade do jogador %d do time %d: ", jogador + 1, time + 1);
                int idade = scanner.nextInt();
                System.out.printf("Digite o peso do jogador %d do time %d (em kg): ", jogador + 1, time + 1);
                double peso = scanner.nextDouble();
                System.out.printf("Digite a altura do jogador %d do time %d (em metros): ", jogador + 1, time + 1);
                double altura = scanner.nextDouble();

                // Contando jogadores com menos de 18 anos
                if (idade < 18) {
                    jogadoresMenores18++;
                }

                // Somando idades para calcular a média por time
                somaIdadesTimes[time] += idade;

                // Somando alturas para calcular a média geral
                somaAlturas += altura;

                // Contando jogadores com mais de 80kg
                if (peso > 80) {
                    jogadoresMais80kg++;
                }
            }
        }

        // Calculando e mostrando os resultados
        System.out.printf("Quantidade de jogadores com idade inferior a 18 anos: %d%n", jogadoresMenores18);

        for (int time = 0; time < NUM_TIMES; time++) {
            double mediaIdadeTime = (double) somaIdadesTimes[time] / JOGADORES_POR_TIME;
            System.out.printf("Média das idades dos jogadores do time %d: %.2f anos%n", time + 1, mediaIdadeTime);
        }

        double mediaAlturaCampeonato = somaAlturas / TOTAL_JOGADORES;
        System.out.printf("Média das alturas de todos os jogadores do campeonato: %.2f metros%n", mediaAlturaCampeonato);
        double porcentagemMais80kg = ((double) jogadoresMais80kg / TOTAL_JOGADORES) * 100;
        System.out.printf("Porcentagem de jogadores com mais de 80kg: %.2f%%%n", porcentagemMais80kg);
                scanner.close();  
            }
        }