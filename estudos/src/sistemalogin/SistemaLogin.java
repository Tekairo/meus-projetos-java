package sistemalogin;

import java.util.Scanner;

public class SistemaLogin {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        //Primeira etapa: Ler
        String usuario = sc.nextLine();
        String senha = sc.nextLine();

        //Segunda etapa: Condição
        if (usuario.equals("admin") && senha.equals("1234")) {
            System.out.println("Login realizado com Sucesso!");

        } else{
            System.out.println("Acesso Negado");
        }
    }

    }
