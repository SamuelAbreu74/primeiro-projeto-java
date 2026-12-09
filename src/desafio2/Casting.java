package desafio2;

public class Casting {
    public static void main(String[] args) {

        // CASTING DE DOUBLE PARA INT
        double decimal = 15.7;
        int inteiro = (int) decimal;

        System.out.println("Casting de double para int: " + inteiro);


        // CONCATENAR CHAR E STRING
        char caractere = '#';
        String nome = "Alura";

        String mensagem = caractere + nome;

        System.out.println(mensagem);
    }
}
