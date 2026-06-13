package lista5;

import java.util.Scanner;


//Exercício 3 - Separando validação	


public class Exercício_3 {

    public static int lerNumero() {

        Scanner ex3 = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = ex3.nextInt();

        return numero;

    }

    public static boolean ehPar(int numero) {

        return numero % 2 == 0;

    }

    public static void mostrarResultado(boolean par) {

        if (par) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é ímpar.");
        }

    }

    public static void main(String[] args) {

        int numero = lerNumero();

        boolean resultado = ehPar(numero);

        mostrarResultado(resultado);

    }
    
    

}