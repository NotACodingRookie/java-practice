package Unit_02.Chapter_05.Q_02_05_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        int J = input.nextInt();

        for (int i = 1; i <= J; i++) {
            for (int j = 1; j <= J; j++) {
                System.out.print(i * j);

                if (j < J) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        input.close();
    }
}
