
import java.util.Scanner;
import java.util.ArrayList;

public class NumberFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number: ");
        int n = sc.nextInt();

        ArrayList<Integer> factors = new ArrayList<>();

        for (int d = 2; d <= n; d++) {
            while (n % d == 0) {
                factors.add(d);
                n = n / d;
            }
        }

        System.out.println("Prime Factors: " + factors);

        sc.close();
    }
}
