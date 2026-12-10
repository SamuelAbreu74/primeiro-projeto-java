package desafio3;

import java.util.Scanner;

public class ComparandoValores {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o primeiro valor: ");
        int num1 = input.nextInt();
        System.out.println("Digite o segundo valor: ");
        int num2 = input.nextInt();


        if(num1 == num2) {
            System.out.println("Os dois valores são iguais.");
        } else if (num1 > num2){
            System.out.println(String.format("Os dois valores são diferentes. O primeiro valor: %d é maior que segundo valor: %d", num1, num2));
        } else {
            System.out.println(String.format("Os dois valores são diferentes. O primeiro valor: %d é maior que segundo valor: %d", num2, num1));
        }
    }
}
