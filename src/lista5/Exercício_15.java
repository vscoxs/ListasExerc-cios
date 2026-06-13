package lista5;


//Exercício 15 - Organizando um jogo completo


public class Exercício_15 {

    public static int criarJogador() {

        return 100;

    }

    public static void iniciarJogo() {

        System.out.println("RPG SIMPLES");

    }

    public static void mostrarMenu() {

        System.out.println("Herói encontra monstro");

    }

    public static int executarTurno(int vida) {

        System.out.println("Monstro ataca");
        return vida - 20;

    }

    public static boolean verificarVitoria(int vida) {

        return vida > 0;

    }

    public static void encerrarJogo(boolean venceu) {

        if (venceu) {

            System.out.println("Venceu");

        } else {

            System.out.println("Perdeu");

        }

    }

    public static void main(String[] args) {

        iniciarJogo();

        int vida = criarJogador();

        mostrarMenu();

        vida = executarTurno(vida);

        System.out.println("Vidas restantes: " + vida);

        boolean venceu = verificarVitoria(vida);

        encerrarJogo(venceu);

    }

}