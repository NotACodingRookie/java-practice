package Unit_02.Chapter_03.Q_02_03_06;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String phrase = input.nextLine();
        String letter = input.nextLine();
        int count = 0;

        for (int i = 0; i <= phrase.length() - letter.length(); i++) {
            if (letter.equals(phrase.substring(i, i + letter.length()))) {
                count++;

                if (count == 1) {
                    System.out.printf("First occurrence: %d\n", i);
                } else if (count == 3) {
                    System.out.printf("Third occurrence: %d\n", i);
                    break;
                }
            }
        }

        input.close();
    }
}