import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int temp = Math.abs(number);
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            int n = temp;

            while (n > 0) {
                count++;
                n = n / 10;
            }
        }

        int[] digits = new int[count];
        int index = 0;

        if (temp == 0) {
            digits[index] = 0;
        } else {
            while (temp > 0) {
                digits[index] = temp % 10;
                temp = temp / 10;
                index++;
            }
        }

        int[] frequency = new int[10];

        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        System.out.println("\nDigit Frequency:");

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " times");
            }
        }

        sc.close();
    }
}