package pratica;

import java.util.Random;
import java.util.Scanner;

public class JogoDeAdivinhacao {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        int numeroAleatorio = new Random().nextInt(100);
        int numeroEscolhido = 0;
        int tentativasRestantes = 10;
        int tentativas = 0;


        System.out.println("=-=-=-= ADIVINHE O NÚMERO =-=-=-=");
        while (tentativas < 10) {

            System.out.println("Tentativas restantes: " + tentativasRestantes--);
            System.out.println("Digite um número entre 0 e 100: ");
            numeroEscolhido = leitura.nextInt();
            tentativas++;

            if(numeroEscolhido == numeroAleatorio) {
                System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-=-=-=-=");
                System.out.println("PARABÉNS!!!! Você acertou o número aleatório era: " + numeroAleatorio);
                System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-=-=-=-=");
                break;
            }
            else if(numeroEscolhido != numeroAleatorio && numeroEscolhido > numeroAleatorio) {
                System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-=-=-=-=");
                System.out.println("Que pena! Seu número é maior que o número aleatório.");
                System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-=-=-=-=");
            } else {
                System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-=-=-=-=");
                System.out.println("Que pena! Seu número é menor que o número aleatório.");
                System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-=-=-=-=");
            }

        }
        if(tentativas == 5) {
            System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-==-=-=-==-=-=-=");
            System.out.println("Suas tentativas acabaram! Tente novamente em outra rodada. O número era: " + numeroAleatorio);
            System.out.println("=-=-=-==-=-=-==-=-=-==-=-=-=-=-=-=-==-=-=-==-=-=-==-=-=-=");
        }
    }
}
