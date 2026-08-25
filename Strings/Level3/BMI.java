import java.util.Scanner;

class BMI {
    static String[][] findBMI(double[][] a) {
        String[][] r = new String[10][4];

        for (int i = 0; i < 10; i++) {
            double w = a[i][0];
            double h = a[i][1] / 100;
            double bmi = w / (h * h);

            String s;
            if (bmi < 18.5)
                s = "Underweight";
            else if (bmi < 25)
                s = "Normal";
            else if (bmi < 30)
                s = "Overweight";
            else
                s = "Obese";

            r[i][0] = "" + a[i][1];
            r[i][1] = "" + w;
            r[i][2] = String.format("%.2f", bmi);
            r[i][3] = s;
        }
        return r;
    }

    static void display(String[][] r) {
        for (int i = 0; i < 10; i++)
            System.out.println(r[i][0] + " " + r[i][1] + " " + r[i][2] + " " + r[i][3]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] a = new double[10][2];

        for (int i = 0; i < 10; i++) {
            a[i][0] = sc.nextDouble();
            a[i][1] = sc.nextDouble();
        }

        display(findBMI(a));
    }
}