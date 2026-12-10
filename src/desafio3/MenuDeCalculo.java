package desafio3;

import java.util.Scanner;

public class MenuDeCalculo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int escolha = 0;
        while (escolha != 3) {
            System.out.println("=============== MENU ===============");
            System.out.println("1 - Calcular área do quadrado");
            System.out.println("2 - Calcular área do círculo");
            System.out.println("3 - Sair");
            System.out.println("====================================");

            System.out.println("Escolha uma opção: ");
            escolha = input.nextInt();


            if(escolha == 3) {
                System.out.println("Finalizando programa...");
                break;
            } else if (escolha == 1) {
                System.out.println("Digite a medida do lado do quadrado (Em cm): ");
                double ladoQuadrado = input.nextDouble();

                double areaQuadrado = ladoQuadrado * ladoQuadrado;

                System.out.println(String.format("A área do seu quadrado é de: %.2fcm²", areaQuadrado));
            } else if (escolha == 2) {
                System.out.println("Digite o raio do seu círculo (Em cm): ");
                double raio = input.nextDouble();

                double areaCirculo = 3.14 * (raio * raio);

                System.out.println(String.format("A área do seu círculo é de %.2fcm²", areaCirculo));
            }else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
