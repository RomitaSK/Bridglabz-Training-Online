
import java.util.Arrays;

public class SortedList {
    public static void main(String[] args) {

        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        int i = 0, j = 0;

        System.out.print("Unique Shared Codes: [");

        boolean first = true;

        while (i < a.length && j < b.length) {

            if (a[i] == b[j]) {

                if (first == false) {
                    System.out.print(", ");
                }

                System.out.print(a[i]);
                first = false;

                int value = a[i];

                while (i < a.length && a[i] == value) {
                    i++;
                }

                while (j < b.length && b[j] == value) {
                    j++;
                }
            }
            else if (a[i] < b[j]) {
                i++;
            }
            else {
                j++;
            }
        }

        System.out.println("]");
    }
}
