
import java.util.Scanner;

public class Calender {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        int days = 0;

        // Check days in each month
        if (month == 1 || month == 3 || month == 5 ||
                month == 7 || month == 8 || month == 10 ||
                month == 12) {
            days = 31;
        }
        else if (month == 4 || month == 6 ||
                month == 9 || month == 11) {
            days = 30;
        }
        else if (month == 2) {

            // Check leap year
            if (year % 400 == 0 ||
                    (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            }
            else {
                days = 28;
            }
        }

        // Calculate next date
        if (day < days) {
            day++;
        }
        else {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d",
                day, month, year);

        sc.close();
    }
}
