
public class GridLogic {
    public static void main(String[] args) {

        int[][] arr = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int n = 3;

        boolean[] row = new boolean[n];
        boolean[] col = new boolean[n];


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (arr[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (row[i] || col[j]) {
                    arr[i][j] = 0;
                }
            }
        }

        // Step 3: Print updated matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
