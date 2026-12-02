package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть рядок (порожній рядок - вихід):");

        while (true) {
            String input = scanner.nextLine();

            if (input.isEmpty()) {
                break;
            }

            String result = TestAutomaton.run(input);
            System.out.println("Кінцевий стан: " + result);
        }

        scanner.close();
    }
}