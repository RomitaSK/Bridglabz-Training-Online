public class MissingNumber {
    public static void main(String[] args) {

        int[] seals = {1, 2, 4, 5, 6};

        int n = seals.length + 1;

        // Calculate expected sum
        int expectedSum = n * (n + 1) / 2;

        // Calculate actual sum
        int actualSum = 0;

        for (int i = 0; i < seals.length; i++) {
            actualSum = actualSum + seals[i];
        }

        // Find missing number
        int missing = expectedSum - actualSum;

        System.out.println("Missing Seal Number: " + missing);
    }
}