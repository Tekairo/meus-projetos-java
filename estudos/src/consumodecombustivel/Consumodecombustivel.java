//  Consumo de combustível
package consumodecombustivel;

import java.util.Scanner;

public class Consumodecombustivel {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Primeiro passo: Ler
        String name = sc.nextLine();
        double distanciaPercorrida = sc.nextDouble();
        double combustivelGasto = sc.nextDouble();

        // Segundo passo: Calcular
        double consumoMedioCarro = distanciaPercorrida / combustivelGasto;

        // Terceiro passo: Texto
        System.out.println("Motorista: " + name);
        System.out.println("Distância: " + distanciaPercorrida + " km ");
        System.out.println("Combustível gasto: " + combustivelGasto + " litros ");
        System.out.println("Consumo médio: " + consumoMedioCarro + " km/l ");
    }
}