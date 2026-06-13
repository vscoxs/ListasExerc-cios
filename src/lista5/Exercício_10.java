package lista5;

import java.util.Scanner;


//Exercício 10 - Sistema de login


public class Exercício_10 {

    public static String lerUsuario(Scanner ex10) {

        System.out.print("Usuário: ");
        return ex10.nextLine();

    }

    public static String lerSenha(Scanner ex10) {

        System.out.print("Senha: ");
        return ex10.nextLine();

    }

    public static boolean validarLogin(String usuario, String senha) {

        return usuario.equals("admin") && senha.equals("1234");

    }

    public static void mostrarResultado(boolean loginValido) {

        if (loginValido) {

            System.out.println("Login realizado com sucesso.");

        } else {

            System.out.println("Usuário ou senha incorretos.");

        }

    }

    public static void main(String[] args) {

        Scanner ex10 = new Scanner(System.in);

        String usuario = lerUsuario(ex10);

        String senha = lerSenha(ex10);

        boolean loginValido = validarLogin(usuario, senha);

        mostrarResultado(loginValido);

        ex10.close();

    }

}