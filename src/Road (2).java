
import java.util.Scanner;

public class Road {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total distance (km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter car mileage (km/L): ");
        double mileage = sc.nextDouble();

        System.out.print("Enter petrol price per liter: ");
        double price = sc.nextDouble();

        System.out.print("Enter number of friends: ");
        int friends = sc.nextInt();

        double fuelNeeded = distance / mileage;
        double totalCost = fuelNeeded * price;
        double share = totalCost / friends;

        System.out.printf("Fuel Needed : %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head : Rs %.2f%n", share);

        sc.close();
    }
}
