import java.util.Scanner;

public class clock {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Minute: ");
        int minute = sc.nextInt();


        double hourAngle = (hour % 12) * 30 + minute * 0.5;


        double minuteAngle = minute * 6;


        double difference = Math.abs(hourAngle - minuteAngle);


        if (difference > 180) {
            difference = 360 - difference;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute
                + " -> " + difference + " degrees");

        sc.close();
    }
}
