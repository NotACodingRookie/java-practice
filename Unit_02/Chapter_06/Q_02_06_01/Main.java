package Unit_02.Chapter_06.Q_02_06_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String message = input.nextLine();
        int K = input.nextInt();
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        for (int i = 0; i < message.length(); i++) {
            String ch = message.substring(i, i + 1);

            if (ch.equals(" ")) {
                System.out.print(" ");
            } else {
                int num = alphabet.indexOf(ch);
                num = (num + K + 26) % 26;
                System.out.print(alphabet.substring(num, num + 1));
            }
        }
        System.out.println();
        
        input.close();
    }
}