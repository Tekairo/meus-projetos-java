// Conversor de Idade

package conversordeidade;

import java.util.Scanner;

public class ConversordeIdade {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

// Primeiro passo: Ler
        String name = sc.nextLine();
        int idade = sc.nextInt();

        // Segundo passo: Calcular
      int meses = idade * 12;
      int dias = idade * 365;

        // Terceiro passo: Mostrar
        System.out.println("Nome: " + name);
        System.out.println("Idade: " + idade);
        System.out.println("Idade (Meses): " + meses);
        System.out.println("Idade (Dias): " + dias);
    }
}