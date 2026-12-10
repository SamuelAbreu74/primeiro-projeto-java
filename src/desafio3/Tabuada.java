package desafio3;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o número que você quer aprender a tabuada: ");
        int numeroDigitado = input.nextInt();

        System.out.println(String.format("======= TABUADA DO %d =======", numeroDigitado));
        for (int i = 1; i < 11; i++) {
            int resultado = numeroDigitado * i;
            System.out.println(String.format("%d x %d = %d ", numeroDigitado, i, resultado));
        }
        System.out.println(String.format("=============================", numeroDigitado));
    }
}
