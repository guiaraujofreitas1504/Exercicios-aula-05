// Guilherme Araujo de Freitas
// RA:1252211622616

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite N: ");
        int n = leitor.nextInt();
        if (n <= 0){
            System.out.print("Valor invalido. N deve ser maior que Zero.");
        }
        else {
            int i = 1;
        
        while (i <= n) {
            System.out.println(i);
            i++;
        }
        System.out.println("Contagem concluida.");
    }
    leitor.close();
    }
}