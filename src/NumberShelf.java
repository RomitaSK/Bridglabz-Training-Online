
public class NumberShelf {
    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 7, 9, 2, 5};

        int counter = 0;

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {

                    System.out.println("First Repeat Found: " +
                            arr[i] + " (at Position " + (i + 1) + ")");

                    counter++;
                    break;
                }
            }

            if (counter > 0) {
                break;
            }
        }

        if (counter == 0) {
            System.out.println("No Repeated Value Found");
        }
    }
}
