
import java.util.Scanner;

public class Thermometer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        System.out.printf("Celsius : %.2f C%n", celsius);
        System.out.printf("Fahrenheit: %.2f F%n", fahrenheit);

        if (celsius >= 37.5) {
            System.out.println("Status : Fever Alert");
        } else {
            System.out.println("Status : Normal Reading");
        }

        sc.close();
    }
}
