package src;

import java.util.Scanner;

class IllegalTriangleException extends Exception {
    public IllegalTriangleException(String message) {
        super(message);
    }
}

public class TriangleException {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter a(1st side): ");
            int a = scanner.nextInt();

            System.out.print("Enter b(2nd side): ");
            int b = scanner.nextInt();

            System.out.print("Enter c(3rd side): ");
            int c = scanner.nextInt();

            checkTriangle(a, b, c);
            System.out.println("Valid triangle!");

        } catch (IllegalTriangleException e) {
            System.out.println("Exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }

    static void checkTriangle(int a, int b, int c) throws IllegalTriangleException {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalTriangleException("All sides must be greater than 0!");
        }

        if ((a + b) <= c || (b + c) <= a || (a + c) <= b) {
            throw new IllegalTriangleException("The sum of any two sides must be greater than the remaining side!");
        }
    }
}
