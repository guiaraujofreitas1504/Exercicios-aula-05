//Guilherme Araujo de Freitas
// RA: 1252211622616

import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o primeiro numero: ");
        double numero1 = leitor.nextDouble();
        System.out.print("Digite o segundo numero: ");
        double numero2 = leitor.nextDouble();
        System.out.println("Operações: 1-Soma 2-Subtração 3-Multiplicação 4-Divisão");
        System.out.print("Escolha: ");
        int escolha = leitor.nextInt();

        switch (escolha) {
            case 1:
                System.out.println("Resultado: " +  (numero1 + numero2));
                break;
            case 2:
                System.out.println("Resultado: " +  (numero1 - numero2));
            case 3:
                System.out.println("Resultado: " +  (numero1 * numero2));
            case 4:
                if (numero2 == 0) {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                }
                else {
                    System.out.println("Resultado: " + (numero1 / numero2));
                }
                break;
            default:
                System.out.println("Erro: Código de operação inválido.");
                break;
        }
        leitor.close();
    }
}