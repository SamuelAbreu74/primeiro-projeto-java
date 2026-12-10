package desafio3;

import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o qualquer valor inteiro para obter seu fatorial: ");
        int num = input.nextInt();

        int fatorial = 0;

        // Verifica se o valor é negativo
        if(num < 0) {
            System.out.println("Valor inválido. Não existe fatorial de números negativos.");
            return;
        }

        // Verifica se é algum dos casos de exceção
        if(num == 0 || num == 1) {
            System.out.println("O valor do fatorial desse número é: 1");
            return;
        }

        // Loop de calculo do fatorial
        for (int i = num - 1; i != 0; i--) {
            fatorial = num * i;
            num = fatorial;
        }

        // Resultado
        System.out.println("O valor do fatorial desse número é: " + fatorial);

    }
}
