package Aprendizado.DSjava.Chapter2.Arithmetic.Exercices;
import java.util.*;

public class R214 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Character>vogais = Arrays.asList('a', 'e', 'i', 'o', 'u');
        int qntVogais = 0;

        System.out.println("Digite uma palavra para contabilizar as vogais: ");
        String palavra = sc.nextLine().toLowerCase();

        for (Character c : palavra.toCharArray()) {
            if (vogais.contains(c)) {
                qntVogais++;
            }
        }
            System.out.println("A quantidade de vogais é: " + qntVogais);
        }
    }


