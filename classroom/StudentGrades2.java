import java.util.Scanner;

public class StudentGrades2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numStudents = scanner.nextInt();

        double[] physics = new double[numStudents];
        double[] chemistry = new double[numStudents];
        double[] maths = new double[numStudents];
        double[] percentages = new double[numStudents];
        char[] grades = new char[numStudents];
        String[] remarks = new String[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + " (out of 100):");

            System.out.print("Physics: ");
            double p = scanner.nextDouble();

            System.out.print("Chemistry: ");
            double c = scanner.nextDouble();

            System.out.print("Maths: ");
            double m = scanner.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Invalid input! Please enter positive values.");
                i--;
                continue;
            }

            physics[i] = p;
            chemistry[i] = c;
            maths[i] = m;
            percentages[i] = (p + c + m) / 3.0;

            if (percentages[i] >= 80) {
                grades[i] = 'A';
                remarks[i] = "(Level 4, above agency-normalized standards)";
            } else if (percentages[i] >= 70) {
                grades[i] = 'B';
                remarks[i] = "(Level 3, at agency-normalized standards)";
            } else if (percentages[i] >= 60) {
                grades[i] = 'C';
                remarks[i] = "(Level 2, below, but approaching agency-normalized standards)";
            } else if (percentages[i] >= 50) {
                grades[i] = 'D';
                remarks[i] = "(Level 1, well below agency-normalized standards)";
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
                remarks[i] = "(Level 1-, too below agency-normalized standards)";
            } else {
                grades[i] = 'R';
                remarks[i] = "(Remedial standards)";
            }
        }

        System.out.println("\n--- Student Results ---");
        for (int i = 0; i < numStudents; i++) {
            System.out.printf("Student %d | Physics: %.2f | Chemistry: %.2f | Maths: %.2f | Percentage: %.2f%% | Grade: %c %s\n",
                    (i + 1), physics[i], chemistry[i], maths[i], percentages[i], grades[i], remarks[i]);
        }

        scanner.close();
    }
}
