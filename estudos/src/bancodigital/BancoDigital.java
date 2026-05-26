package bancodigital;

import java.util.Scanner;

public class BancoDigital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 1000;

        System.out.println("=== BANCO DIGITAL ===");
        System.out.println("1 - Ver saldo");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");

        int opcao = sc.nextInt();

        if (opcao == 1) {
            System.out.println("Seu saldo é: " + saldo);

        } else if (opcao == 2) {
            System.out.println("Digite o valor do depósito:");
            double deposito = sc.nextDouble();

            saldo = saldo + deposito;

            System.out.println("O seu novo saldo é: " + saldo);

        } else if (opcao == 3) {
            System.out.println("Digite o valor do saque:");
            double saque = sc.nextDouble();

            if (saque <= saldo) {
                saldo = saldo - saque;
                System.out.println("Saque realizado com sucesso!");
                System.out.println("Seu novo saldo é: " + saldo);
            } else {
                System.out.println("Saldo insuficiente.");
            }

        } else {
            System.out.println("Opção inválida.");
        }

        sc.close();
    }
}

