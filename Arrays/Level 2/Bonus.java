import java.util.Scanner;
class Bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] data = new double[10][4];
        double totalBonus = 0, totalOld = 0, totalNew = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();
            System.out.print("Enter years of service: ");
            double years = sc.nextDouble();
            if (salary <= 0 || years < 0) {
                System.out.println("Invalid input!");
                i--;
                continue;
            }
            double bonus = years > 5 ? salary * 0.05 : salary * 0.02;
            double newSalary = salary + bonus;
            data[i][0] = salary;
            data[i][1] = years;
            data[i][2] = bonus;
            data[i][3] = newSalary;
            totalOld += salary;
            totalBonus += bonus;
            totalNew += newSalary;
        }
        System.out.println("Total Old Salary = " + totalOld);
        System.out.println("Total Bonus = " + totalBonus);
        System.out.println("Total New Salary = " + totalNew);
    }
}