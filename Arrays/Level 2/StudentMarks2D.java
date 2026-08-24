import java.util.Scanner;

class StudentMarks2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        double[][] marks = new double[n][3];
        double[] percentage = new double[n];
        char[] grade = new char[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1));

            for (int j = 0; j < 3; j++)
                marks[i][j] = sc.nextDouble();

            if (marks[i][0] < 0 || marks[i][1] < 0 || marks[i][2] < 0) {
                System.out.println("Enter positive marks!");
                i--;
                continue;
            }

            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;

            if (percentage[i] >= 90)
                grade[i] = 'A';
            else if (percentage[i] >= 80)
                grade[i] = 'B';
            else if (percentage[i] >= 70)
                grade[i] = 'C';
            else if (percentage[i] >= 60)
                grade[i] = 'D';
            else if (percentage[i] >= 50)
                grade[i] = 'E';
            else
                grade[i] = 'F';
        }

        for (int i = 0; i < n; i++)
            System.out.println("Student " + (i + 1) +
                    " Percentage = " + percentage[i] +
                    ", Grade = " + grade[i]);
    }
}