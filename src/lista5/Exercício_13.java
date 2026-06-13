package lista5;


//Exercício 13 - RPG simples


public class Exercício_13 {

    public static int criarPersonagem() {

        return 100; // vida inicial

    }

    public static void mostrarStatus(int vida) {

        System.out.println("Vida atual: " + vida);

    }

    public static void atacar() {

        System.out.println("O personagem atacou!");

    }

    public static int receberDano(int vida, int dano) {

        return vida - dano;

    }

    public static int curar(int vida, int cura) {

        return vida + cura;

    }

    public static void main(String[] args) {

        int vida = criarPersonagem();

        mostrarStatus(vida);

        atacar();

        vida = receberDano(vida, 30);

        System.out.println("Recebeu 30 de dano.");
        mostrarStatus(vida);

        vida = curar(vida, 20);

        System.out.println("Recuperou 20 de vida.");
        mostrarStatus(vida);

    }

}