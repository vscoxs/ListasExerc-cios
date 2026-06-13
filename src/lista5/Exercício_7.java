package lista5;


//Exercício 7 - Contador inteligente	


public class Exercício_7 {

    public static void mostrarNumeros() {

        System.out.println("Números de 1 a 100:");

        for (int i = 1; i <= 100; i++) {

            System.out.println(i);

        }

    }

    public static void mostrarPares() {

        System.out.println("\nNúmeros pares:");

        for (int i = 1; i <= 100; i++) {

            if (i % 2 == 0) {

                System.out.println(i);

            }

        }

    }

    public static void mostrarImpares() {

        System.out.println("\nNúmeros ímpares:");

        for (int i = 1; i <= 100; i++) {

            if (i % 2 != 0) {

                System.out.println(i);

            }

        }

    }

    public static void main(String[] args) {

        mostrarNumeros();

        mostrarPares();

        mostrarImpares();

    }

}