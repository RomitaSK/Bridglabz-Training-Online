
public class Warehouse1 {
    public static void main(String[] args) {

        int[] arr = {1, 7, 3, 6, 5, 6};

        int total = 0;
        int left = 0;
        boolean found = false;


        for (int i = 0; i < arr.length; i++) {
            total = total + arr[i];
        }


        for (int i = 0; i < arr.length; i++) {

            int right = total - left - arr[i];

            if (left == right) {
                System.out.println("Balance Point: Slot " + (i + 1) +
                        " (Weight: " + arr[i] + ")");
                found = true;
                break;
            }

            left = left + arr[i];
        }

        if (!found) {
            System.out.println("No Balance Point");
        }
    }
}
