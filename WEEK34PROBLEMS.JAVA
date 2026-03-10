import java.util.Scanner;

public class WEEK34PROBLEMS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int year = input.nextInt();

        if (year < 1582) {
            System.out.println("The year " + year + " is not valid. Gregorian calendar starts from 1582.");
        } else if (year % 400 == 0) {
            System.out.println("The year " + year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println("The year " + year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println("The year " + year + " is a Leap Year");
        } else {
            System.out.println("The year " + year + " is not a Leap Year");
        }

        input.close();
    }
}