public class StudentMarks {
    public static void main(String[] args) {

        int[][] marks = {
                {80, 70, 90},
                {60, 80, 70},
                {100, 90, 80}
        };

        // Row Average (Student Average)
        for (int i = 0; i < 3; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            double average = total / 3.0;

            System.out.printf("Student %d Avg: %.2f | ", i + 1, average);
        }

        System.out.println();

        // Column Average (Subject Average)
        for (int j = 0; j < 3; j++) {

            int total = 0;

            for (int i = 0; i < 3; i++) {
                total = total + marks[i][j];
            }

            double average = total / 3.0;

            System.out.printf("Subject %d Avg: %.2f | ", j + 1, average);
        }
    }
}