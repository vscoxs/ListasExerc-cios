package lista5;

import java.util.Scanner;


//Exercício 5 - Calculadora organizada


public class Exercício_5 {

    public static void mostrarMenu() {

        System.out.println("1 - Somar");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");

    }

    public static double lerNumero(Scanner ex5) {

        System.out.print("Digite um número: ");
        return ex5.nextDouble();

    }

    public static double somar(double n1, double n2) {

        return n1 + n2;

    }

    public static double subtrair(double n1, double n2) {

        return n1 - n2;

    }

    public static double multiplicar(double n1, double n2) {

        return n1 * n2;

    }

    public static double dividir(double n1, double n2) {

        return n1 / n2;

    }

    public static void main(String[] args) {

        Scanner ex5 = new Scanner(System.in);

        mostrarMenu();

        System.out.print("Escolha uma opção: ");
        int opcao = ex5.nextInt();

        double num1 = lerNumero(ex5);
        double num2 = lerNumero(ex5);

        double resultado = 0;

        switch (opcao) {

        case 1:
            resultado = somar(num1, num2);
            break;

        case 2:
            resultado = subtrair(num1, num2);
            break;

        case 3:
            resultado = multiplicar(num1, num2);
            break;

        case 4:
            resultado = dividir(num1, num2);
            break;

        default:
            System.out.println("Opção inválida");
            ex5.close();
            return;

        }

        System.out.println("Resultado: " + resultado);

        ex5.close();

    }

}