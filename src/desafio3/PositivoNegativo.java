package desafio3;

import java.util.Scanner;

public class PositivoNegativo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite qualquer número: ");
        int valorDigitado =  input.nextInt();

        if(valorDigitado < 0) {
            System.out.println("Número Negativo");
        } else {
            System.out.println("Número Positivo");
        }
    }
}
