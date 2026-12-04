package Unit_02.Chapter_05.Q_02_05_03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int P = input.nextInt();

        for (int i = P; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j);

                if (j > 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        input.close();
    }
}