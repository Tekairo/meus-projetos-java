// Calculadora da Média Final das Notas

package calculadora;

import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int nota1 = sc.nextInt();
        int nota2 = sc.nextInt();

        double media = (nota1 + nota2) / 2.0;

        System.out.println("Nome: " + name);
        System.out.println("Média: " + media);
    }
}