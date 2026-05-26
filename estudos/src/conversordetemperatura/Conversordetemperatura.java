// Conversor de temperatura
package conversordetemperatura;

import java.util.Scanner;

public class Conversordetemperatura {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Primeiro passo: Ler
        String name = sc.nextLine();
        double celsius = sc.nextDouble();

        // Segundo passo: Calcular
        double Fahrenheit = (celsius * 9/5) + 32;
        double Kelvin = (celsius + 273.15);

        // Terceiro passo: Mostrar
        System.out.println("Cidade: " + name);
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + Fahrenheit);
        System.out.println("Kelvin: " + Kelvin);
    }
}