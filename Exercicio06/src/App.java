//Guilherme Araujo de Freitas
// RA:1252211622616

import java.util.Scanner;
public class App {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o número: ");
        int n = leitor.nextInt();
        int multiplicador = 1;
        while (multiplicador <= 10) {
            int resultado = n * multiplicador;
            System.out.println(n + " x " + multiplicador + " = " + resultado);
            multiplicador++;
        }
        leitor.close();
    }
}