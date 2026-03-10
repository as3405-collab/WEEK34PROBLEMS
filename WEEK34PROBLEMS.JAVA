import java.util.Scanner;

public class WEEK34PROBLEMS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take user input for number
        int number = input.nextInt();

        // Check if the number is divisible by 5 using modulus operator
        boolean isDivisible = (number % 5 == 0);

        // Display the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        input.close();
    }
}