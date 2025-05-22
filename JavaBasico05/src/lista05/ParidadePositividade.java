package lista05;

import java.util.Scanner;

public class ParidadePositividade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        if (numero > 0) {
            System.out.print("Positivo");
        } else if (numero < 0) {
            System.out.print("Negativo");
        } else {
            System.out.print("Zero");
        }

        if (numero != 0) {
            if (numero % 2 == 0) {
                System.out.println(" e Par.");
            } else {
                System.out.println(" e Ímpar.");
            }
        } else {
            System.out.println(".");
        }

        sc.close();
    }
}
