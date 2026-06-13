package lista5;

import java.util.Scanner;


//Exercício 6 - Tabuada modular	


public class Exercício_6 {

    public static int lerNumero(Scanner ex6) {

        System.out.print("Digite um número: ");
        return ex6.nextInt();

    }

    public static void mostrarLinha(int numero, int multiplicador) {

        System.out.println(numero + " x " + multiplicador + " = " + (numero * multiplicador));

    }

    public static void exibirTabuada(int numero) {

        for (int i = 1; i <= 10; i++) {

            mostrarLinha(numero, i);

        }

    }

    public static void main(String[] args) {

        Scanner ex6 = new Scanner(System.in);

        int numero = lerNumero(ex6);

        exibirTabuada(numero);

        ex6.close();

    }

}