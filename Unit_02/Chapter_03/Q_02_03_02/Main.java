package Unit_02.Chapter_03.Q_02_03_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String str = input.nextLine().toUpperCase();

        int r = 0;
        int s = 0;
        int t = 0;
        int l = 0;
        int n = 0;
        int e = 0;

        for (int i = 0; i < str.length(); i++) {
            char letter = str.charAt(i);

            if (letter == 'R') {
                r++;
            } else if (letter == 'S') {
                s++;
            } else if (letter == 'T') {
                t++;
            } else if (letter == 'L') {
                l++;
            } else if (letter == 'N') {
                n++;
            } else if (letter == 'E') {
                e++;
            }
        }

        System.out.printf("R: %d \n", r);
        System.out.printf("S: %d \n", s);
        System.out.printf("T: %d \n", t);
        System.out.printf("L: %d \n", l);
        System.out.printf("N: %d \n", n);
        System.out.printf("E: %d \n", e);

        input.close();
    }

}

