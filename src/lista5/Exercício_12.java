package lista5;

import java.util.Random;
import java.util.Scanner;


//Exercício 12 - Pedra, Papel ou Tesoura


public class Exercício_12 {

    public static void mostrarMenu() {

        System.out.println("1 - Pedra");
        System.out.println("2 - Papel");
        System.out.println("3 - Tesoura");

    }

    public static int jogadaJogador(Scanner ex12) {

        System.out.print("Escolha uma opção: ");
        return ex12.nextInt();

    }

    public static int jogadaComputador() {

        Random random = new Random();

        return random.nextInt(3) + 1;

    }

    public static String verificarVencedor(int jogador, int computador) {

        if (jogador == computador) {

            return "Empate";

        } else if ((jogador == 1 && computador == 3)
                || (jogador == 2 && computador == 1)
                || (jogador == 3 && computador == 2)) {

            return "Jogador";

        } else {

            return "Computador";

        }

    }

    public static void mostrarResultado(int jogador, int computador, String vencedor) {

        System.out.println("Jogador escolheu: " + jogador);
        System.out.println("Computador escolheu: " + computador);
        System.out.println("Resultado: " + vencedor);

    }

    public static void main(String[] args) {

        Scanner ex12 = new Scanner(System.in);

        mostrarMenu();

        int jogador = jogadaJogador(ex12);

        int computador = jogadaComputador();

        String vencedor = verificarVencedor(jogador, computador);

        mostrarResultado(jogador, computador, vencedor);

        ex12.close();

    }

}