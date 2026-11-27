package Aprendizado.BeeCrowd;

import java.util.Scanner;
import java.util.*;

public class BEE1036 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.println("Digite 3 valores: ");
        double A = scanner.nextDouble();
        double B = scanner.nextDouble();
        double C = scanner.nextDouble();

        double delta = (B * B)-(4 * A * C);

        if (delta < 0 || A==0){
            System.out.println("Impossivel Calcular");
        } else {
            double bhaskaraPositivo = (-B + Math.sqrt(delta))/(2 * A);
            double bhaskaraNegativo = (-B - Math.sqrt(delta))/(2 * A);

            System.out.printf("R1 = %.5f%n", bhaskaraPositivo);
            System.out.printf("R2 = %.5f%n", bhaskaraNegativo);
        }
        scanner.close();
    }
}
