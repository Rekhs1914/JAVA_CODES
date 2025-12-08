package basic;
import java.util.Scanner;

public class Salary {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salary = 50000;
        double leaveDeduction = 0;
        double ratingDeduction = 0;

        System.out.println("Enter your leave days:");
        int x = sc.nextInt();

        System.out.println("Enter your rating:");
        int y = sc.nextInt();

        // Leave deduction
        if (x > 5) {
            leaveDeduction = (x - 5) * 500;
        }

        // Rating deduction
        if (y >= 90) {
            ratingDeduction = 0;
        } else if (y >= 75) {
            ratingDeduction = salary * 0.02;
        } else {
            ratingDeduction = salary * 0.05;
        }

        // Calculate final salary
        double finalSalary = salary - leaveDeduction - ratingDeduction;

        System.out.println("Final Salary: " + finalSalary);

        sc.close();
    }
}
