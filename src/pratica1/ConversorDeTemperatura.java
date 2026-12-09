package pratica1;

public class ConversorDeTemperatura {
    public static void main(String[] args) {
        double celsius = 29.3;
        double fahrenheit = (celsius * 1.8) + 32;


        System.out.println(String.format("%.2f °C é equivalente a %.2f °F", celsius, fahrenheit));


        int fahrenheitInteiro = (int) fahrenheit;
        System.out.println("A temperatura em Fahrenheit inteira é: " + fahrenheitInteiro + "°F");
    }
}
