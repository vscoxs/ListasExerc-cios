package lista5;

import java.util.Scanner;

//Exercício 14 - Caixa eletrônico

public class Exercício_14 {

    public static void mostrarMenu() {

        System.out.println("\n1 - Depositar");
        System.out.println("2 - Sacar");
        System.out.println("3 - Consultar saldo");
        System.out.println("4 - Encerrar");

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

    public static void encerrarSistema() {

        System.out.println("Sistema encerrado.");

    }

    public static void main(String[] args) {

        Scanner ex14 = new Scanner(System.in);

        double saldo = 0;
        int opcao;

        do {

            mostrarMenu();

            System.out.print("Escolha uma opção: ");
            opcao = ex14.nextInt();

            switch (opcao) {

            case 1:

                System.out.print("Valor do depósito: ");
                saldo = depositar(saldo, ex14.nextDouble());

                break;

            case 2:

                System.out.print("Valor do saque: ");
                saldo = sacar(saldo, ex14.nextDouble());

                break;

            case 3:

                consultarSaldo(saldo);

                break;

            case 4:

                encerrarSistema();

                break;

            default:

                System.out.println("Opção inválida.");

            }

        } while (opcao != 4);

        ex14.close();

    }

}