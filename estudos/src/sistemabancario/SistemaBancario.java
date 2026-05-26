package sistemabancario;

import java.util.Scanner;

public class SistemaBancario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Primeira etapa: Ler
        String name = sc.nextLine();
        double saldoConta = sc.nextDouble();
        double valorSaque = sc.nextDouble();

        // Segunda etapa: Mostrar
        System.out.println("Nome do Cliente: " + name);
        System.out.println("Saldo atual: " + saldoConta);

        // Terceira etapa: Condição
        if (valorSaque <= saldoConta) {

            double saldoFinal = saldoConta - valorSaque;

            System.out.println("Saque realizado com sucesso");
            System.out.println("Saldo Final: " + saldoFinal);

        } else {

            System.out.println("Saldo insuficiente");
        }

    }

}