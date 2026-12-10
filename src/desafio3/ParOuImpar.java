package desafio3;

import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite qualquer valor inteiro: ");
        int num = input.nextInt();

        if(num % 2 == 0){
            System.out.println("Esse número é PAR");
        } else {
            System.out.println("Esse número é ÍMPAR");
        }
    }
}
