package Aprendizado.DSjava.Chapter2.Arithmetic.Exercices;
import java.util.*;

public class R213 {
    public static void main(String[] args) {
        int[] fio = new int[10];
        try {
            for (int i = 0; i < fio.length; i++) {
                fio[i] = i + 1;
            }}
        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Dont try buffer overflow attack in Java!");
            System.out.println(e.getMessage());
        }
        System.out.println(Arrays.toString((fio)));

    }
}
