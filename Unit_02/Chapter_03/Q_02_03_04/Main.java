package Unit_02.Chapter_03.Q_02_03_04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int k = input.nextInt();

        for (int i = a; i <= b; i += k) {
            System.out.println(i);
        }

        input.close();
    }
}
