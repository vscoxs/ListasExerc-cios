package lista5;

import java.util.Scanner;


// Exercício 8 - Organizando entrada de dados


public class Exercício_8 {

    public static String lerNome(Scanner ex8) {

        System.out.print("Digite seu nome: ");
        return ex8.nextLine();

    }

    public static int lerIdade(Scanner ex8) {

        System.out.print("Digite sua idade: ");
        return ex8.nextInt();

    }

    public static String lerCidade(Scanner ex8) {

        ex8.nextLine();

        System.out.print("Digite sua cidade: ");
        return ex8.nextLine();

    }

    public static void mostrarResumo(String nome, int idade, String cidade) {

        System.out.println("\nResumo:");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Cidade: " + cidade);

    }

    public static void main(String[] args) {

        Scanner ex8 = new Scanner(System.in);

        String nome = lerNome(ex8);

        int idade = lerIdade(ex8);

        String cidade = lerCidade(ex8);

        mostrarResumo(nome, idade, cidade);

        ex8.close();

    }

}