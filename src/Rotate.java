import java.util.Arrays;

public class Rotate {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};
        int k = 2;
        int n = arr.length;

        k = k % n;

        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            temp[i] = arr[(i + k) % n];
        }

        System.out.println("Updated Shelf: " + Arrays.toString(temp));
    }
}