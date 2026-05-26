//  Aumento de salário
package aumentodesalario;

import java.util.Scanner;

public class Aumentodesalário {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Primeiro passo: Ler
        String name = sc.nextLine();
        double salario = sc.nextDouble();
        double porcentagem = sc.nextDouble();

        // Segundo passo: Calcular
        double VA = salario * porcentagem / 100;
        double NS = salario + VA;

        // Terceiro passo: Texto
        System.out.println("Funcionário:" + name);
        System.out.println("Salário atual:" + salario);
        System.out.println("Aumento:" + VA);
        System.out.println("Novo Salário:" + NS);
    }
}