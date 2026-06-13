package lista5;

import java.util.Scanner;
import java.util.Random;


//Exercício 11 - Jogo de adivinhação


public class Exercício_11 {

    public static int sortearNumero() {

        Random random = new Random();

        return random.nextInt(10) + 1;

    }

    public static int lerPalpite(Scanner ex11) {

        System.out.print("Digite seu palpite: ");
        return ex11.nextInt();

    }

    public static boolean verificarAcerto(int numeroSorteado, int palpite) {

        return numeroSorteado == palpite;

    }

    public static void mostrarDica(int numeroSorteado, int palpite) {

        if (palpite < numeroSorteado) {

            System.out.println("Tente um número maior.");

        } else {

            System.out.println("Tente um número menor.");

        }

    }

    public static void mostrarVitoria() {

        System.out.println("Parabéns! Você acertou!");

    }

    public static void main(String[] args) {

        Scanner ex11 = new Scanner(System.in);

        int numeroSorteado = sortearNumero();

        boolean acertou = false;

        while (!acertou) {

            int palpite = lerPalpite(ex11);

            acertou = verificarAcerto(numeroSorteado, palpite);

            if (acertou) {

                mostrarVitoria();

            } else {

                mostrarDica(numeroSorteado, palpite);

            }

        }

        ex11.close();

    }

}