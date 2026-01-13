package de.fotrapsy;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Integer zahl1;
    static Integer zahl2;
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int i = 3;
        while (i > 0) { i--;
            System.out.println("Hello World");
        }
        System.out.println("schreibe 2 Zahlen die addiert werden sollen");
        System.out.println("die Erste:");
        Integer S_zahl1 = scanner.nextInt();
        System.out.println("die Zweite:");
        Integer S_zahl2 = scanner.nextInt();
        plusrechner(S_zahl1, S_zahl2);

    }
    public static void plusrechner(Integer zahl1, Integer zahl2) {
        Integer sum;
        sum =Integer.sum(zahl1, zahl2);
        System.out.println("das ergebnis ist: " + sum);

    }

}