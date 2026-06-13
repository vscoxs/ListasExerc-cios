package lista5;


//Exercício 2 - Separando cálculo


public class Exercício_2 {

    public static int somar(int n1, int n2) {

        return n1 + n2;

    }

    public static void mostrarResultado(int resultado) {

        System.out.println("Resultado: " + resultado);

    }

    public static void main(String[] args) {

        int n1 = 10;
        int n2 = 20;

        int soma = somar(n1, n2);

        mostrarResultado(soma);

    }

}