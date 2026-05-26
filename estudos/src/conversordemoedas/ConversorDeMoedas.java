// Conversor de Moedas
package conversordemoedas;

import java.util.Scanner;

public class ConversorDeMoedas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Primeiro passo: Ler
        String name = sc.nextLine();
        double valorEmReais = sc.nextDouble();
        double cotacaoDoDolar = sc.nextDouble();

        //Segundo passo: Calcular
        double valorConvertido = valorEmReais / cotacaoDoDolar;

        //Terceiro passo: Print
        System.out.println("Cliente: " + name);
        System.out.println("Valor em reais: " + valorEmReais);
        System.out.println("Cotação do Dólar: " + cotacaoDoDolar);
        System.out.println("Valor convertido: " + valorConvertido + " dólares");
    }
}
