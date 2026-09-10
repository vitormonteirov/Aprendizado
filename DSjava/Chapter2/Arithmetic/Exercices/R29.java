package Aprendizado.DSjava.Chapter2.Arithmetic.Exercices;

import Aprendizado.DSjava.Chapter2.Arithmetic.Exercices.Progression.ArithProgression;
import Aprendizado.DSjava.Chapter2.Arithmetic.Exercices.Progression.Progression;

public class R29 {
    public static void main(String[] args) {
        Progression prog = new ArithProgression(128);
        prog.printProgression(20000);
    }
}
