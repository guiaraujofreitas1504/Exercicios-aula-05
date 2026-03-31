//Guilherme Araujo de Freitas
// RA:1252211622616

import java.util.Scanner;
public class App {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero = -1;
        int somaTotal = 0;
        while (numero != 0) {
            System.out.print("Digite um número (0 para encerrar): ");
            numero = leitor.nextInt();
            somaTotal = somaTotal + numero;
        }
        System.out.println("Soma total: " + somaTotal);
        leitor.close();
    }
}