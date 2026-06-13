package lista5;

import java.util.Scanner;


//Exercício 9 - Sistema bancário simples		


public class Exercício_9 {

    public static void mostrarMenu() {

        System.out.println("\n1 - Depositar");
        System.out.println("2 - Sacar");
        System.out.println("3 - Consultar saldo");
        System.out.println("4 - Sair");

    }

    public static double depositar(double saldo, double valor) {

        return saldo + valor;

    }

    public static double sacar(double saldo, double valor) {

        if (valor <= saldo) {

            return saldo - valor;

        }

        System.out.println("Saldo insuficiente.");
        return saldo;

    }

    public static void consultarSaldo(double saldo) {

        System.out.println("Saldo atual: R$ " + saldo);

    }

    public static void main(String[] args) {

        Scanner ex9 = new Scanner(System.in);

        double saldo = 0;
        int opcao;

        do {

            mostrarMenu();

            System.out.print("Escolha uma opção: ");
            opcao = ex9.nextInt();

            switch (opcao) {

            case 1:

                System.out.print("Valor do depósito: ");
                double deposito = ex9.nextDouble();

                saldo = depositar(saldo, deposito);

                break;

            case 2:

                System.out.print("Valor do saque: ");
                double saque = ex9.nextDouble();

                saldo = sacar(saldo, saque);

                break;

            case 3:

                consultarSaldo(saldo);

                break;

            case 4:

                System.out.println("Encerrando sistema.");

                break;

            default:

                System.out.println("Opção inválida.");

            }

        } while (opcao != 4);

        ex9.close();

    }

}