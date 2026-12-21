
import java.util.Scanner;

public class Egg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total eggs collected: ");
        int eggs = sc.nextInt();

        int fullTrays = eggs / 12;
        int leftoverEggs = eggs % 12;

        System.out.println("Total Eggs : " + eggs);
        System.out.println("Full Trays(12): " + fullTrays);
        System.out.println("Leftover Eggs : " + leftoverEggs);

        sc.close();
    }
}
