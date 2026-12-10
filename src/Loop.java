import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        // Inicializa o Scanner
        Scanner leitura = new Scanner(System.in);
        double media = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {


            //  Recebe avaliação de 0 a 10
            System.out.println("Diga sua nota para o filme (0 a 10):");
            nota = leitura.nextDouble();
            media += nota;

        }

        System.out.println("Média de avaliações:  " + media / 3);



    }
}
