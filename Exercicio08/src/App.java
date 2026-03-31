//Guilherme Araujo de Freitas
// RA:1252211622616

import java.util.Scanner;
public class App {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numeroSecreto = 42;
        int tentativa = 1;
        boolean acertou = false;

        System.out.println("Tente adivinhar o numero secreto (1 a 100).");

        while (tentativa <= 5) {
            System.out.print("Tentativa " +  tentativa + ": ");
            int chute = leitor.nextInt();
            if (chute == numeroSecreto) {
                System.out.println("Parabéns, você acertou na tentativa "+ tentativa + "!");
                acertou = true;
                break;
            }
            else if (chute < numeroSecreto) {
                System.out.println("Muito baixo, tente um numero maior.");
            }
            else{
                System.out.println("Muito alto, tente um numero menor.");
            }
            tentativa++;
        }
        if (!acertou){
            System.out.println("Você não acertou. O numero secreto era " + numeroSecreto + ".");
        }
        leitor.close();
    }
}