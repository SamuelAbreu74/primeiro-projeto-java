package desafio2;

public class Exercicios {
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

        // CALCULANDO DIFERENTES TIPOS
        double precoProduto = 74.7;
        int quantidade = 2;
        double valorTotal = precoProduto * quantidade;

        String mensagemPagar = "O valor total a ser pago é : R$" + valorTotal;

        System.out.println(mensagemPagar);


        // CONVERSÃO DE VALOR
        double valorEmDolares = 12.7;
        double valorReaisConvertido = valorEmDolares * 4.94;

        System.out.println(String.format("$%.2f é equivalente a R$%.2f", valorEmDolares, valorReaisConvertido));

        // CALCULAR DESCONTO
        double precoOriginal = 174.2;
        int desconto = 50;
        double percentualDesconto = (double) desconto / 100;
        double valorDescontado = precoOriginal * percentualDesconto;
        double valorParaPagar = precoOriginal - valorDescontado;

        System.out.println(String.format("""
                =-=--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
                O valor total é de: R$%.2f"
                Porcentagem de Desconto: %d%%
                Valor do desconto: R$%.2f
                Valor a pagar: R$%.2f
                =-=--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
                """, precoOriginal, desconto, valorDescontado, valorParaPagar));


    }
}
