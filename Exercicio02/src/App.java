//Guilherme Araujo de Freitas
// RA: 1252211622616

import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Lado A: ");
        double ladoA = leitor.nextDouble();
        System.out.print("Lado B: ");
        double ladoB = leitor.nextDouble();
        System.out.print("Lado C: ");
        double ladoC = leitor.nextDouble();

        if (ladoA == ladoB && ladoB == ladoC){
            System.out.println("Triângulo Equilátero.");
        }
        else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC){
            System.out.println("Triângulo Isósceles.");
        }
        else {
            System.out.println("Triângulo Escaleno.");
        }
        leitor.close();
    }
}