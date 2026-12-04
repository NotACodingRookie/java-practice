package Unit_02.Chapter_06.Q_02_06_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String message = input.nextLine();
        int K1 = input.nextInt();
        int K2 = input.nextInt();
        int K3 = input.nextInt();

        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";

        int count = 0;

        for (int i = 0; i < message.length(); i++) {
            String ch = message.substring(i, i + 1);
            int K = 0;

            if (upper.indexOf(ch) != -1) {
                if (count % 3 == 0) {
                    K = K1;
                } else if (count % 3 == 1) {
                    K = K2;
                } else {
                    K = K3;
                }

                int num = (upper.indexOf(ch) + K + 26) % 26;
                System.out.print(upper.substring(num, num + 1));
                count++;
            } else if (lower.indexOf(ch) != -1) {
                if (count % 3 == 0) {
                    K = K1;
                } else if (count % 3 == 1) {
                    K = K2;
                } else {
                    K = K3;
                }

                int num = (lower.indexOf(ch) + K + 26) % 26;
                System.out.print(lower.substring(num, num + 1));
                count++;
            } else {
                System.out.print(ch);
            }
        }

        System.out.println();

        input.close();
    }
}
