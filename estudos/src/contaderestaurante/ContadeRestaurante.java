// Conta de Restaurante
package contaderestaurante;

import java.util.Scanner;

public class ContadeRestaurante {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Primeiro passo: Ler
        String name = sc.nextLine();
        double conta = sc.nextDouble();
        double gorgeta = sc.nextDouble();

        // Segundo passo: Calcular
        double VG = conta * gorgeta / 100;
        double TC = VG + conta;

        // Terceiro passo: Mostrar
        System.out.println("Cliente: " + name);
        System.out.println("Conta: " + conta);
        System.out.println("Gorjeta: " + gorgeta);
        System.out.println("Total: " + TC);
    }

    }