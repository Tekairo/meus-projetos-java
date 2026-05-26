// Salário e Bônus

package salarioebonus;

import java.util.Scanner;

public class SalárioeBônus {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Primeiro passo: Ler
        String name = sc.nextLine();
        double salario = sc.nextDouble();
        double bonus = sc.nextDouble();

        // Segundo passo: Calcular
        double SF = salario + bonus;
        double SA = SF * 12;

        // Terceiro passo: Mostrar
        System.out.println("Funcionário: " + name);
        System.out.println("Salário base: " + salario);
        System.out.println("Bônus: " + bonus);
        System.out.println("Salário final: " + SF);
        System.out.println("Salário Anual: " + SA);
    }
}