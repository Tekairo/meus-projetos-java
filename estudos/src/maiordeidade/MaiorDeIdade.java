package maiordeidade;

import java.util.Scanner;

public class MaiorDeIdade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //First step: Read
        String name = sc.nextLine();
        int idade = sc.nextInt();

        // Second step: Write
        System.out.println("Nome: " + name);
        System.out.println("Idade: " + idade);

    //Third step: True or False
        if (idade >= 18) {

        System.out.println("Maior de Idade");

    } else {

        System.out.println("Menor de Idade");}

    }

}
