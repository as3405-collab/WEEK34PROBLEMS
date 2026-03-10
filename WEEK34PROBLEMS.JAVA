import java.util.Scanner;

public class WEEK34PROBLEMS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double salary         = input.nextDouble();
        int yearsOfService    = input.nextInt();

        if (yearsOfService > 5) {
            double bonus = salary * 5.0 / 100;
            System.out.println("The bonus amount for the employee is INR " + bonus);
        } else {
            System.out.println("The employee is not eligible for a bonus");
        }

        input.close();
    }
}