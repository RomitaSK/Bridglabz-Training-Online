
public class TwoLine {
    public static void main(String[] args) {

        int[][] arr = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };

        int target = arr[0][0] + arr[0][1] + arr[0][2];
        boolean magic = true;


        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum = sum + arr[i][j];
            }

            if (sum != target) {
                magic = false;
                break;
            }
        }


        for (int j = 0; j < 3 && magic; j++) {
            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum = sum + arr[i][j];
            }

            if (sum != target) {
                magic = false;
                break;
            }
        }


        int diagonal1 = arr[0][0] + arr[1][1] + arr[2][2];
        int diagonal2 = arr[0][2] + arr[1][1] + arr[2][0];

        if (diagonal1 != target || diagonal2 != target) {
            magic = false;
        }

        if (magic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }
    }
}
