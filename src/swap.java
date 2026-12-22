import java.util.Arrays;

public class swap {
    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        int index = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                int temp = arr[i];
                arr[i] = arr[index];
                arr[index] = temp;

                index++;
            }
        }

        System.out.println("Compacted Row: " + Arrays.toString(arr));
    }
}