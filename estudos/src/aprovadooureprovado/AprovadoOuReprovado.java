package aprovadooureprovado;

import java.util.Scanner;

public class AprovadoOuReprovado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Leitura do código
        String name = sc.nextLine();
        int notaFinal = sc.nextInt();

        //Verificar False ou True
        if (notaFinal >= 7) {


            System.out.println("APROVADO");

        } else {

        }
        System.out.println("REPROVADO");
    }
}
