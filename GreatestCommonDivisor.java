import java.util.Scanner;

public class GreatestCommonDivisor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        System.out.print("Enter first integer: ");
        int num1 = input.nextInt();

        System.out.print("Enter second integer: ");
        int num2 = input.nextInt();

        int result = gcd(num1, num2);

        System.out.println("The greatest common divisor for " + num1 + " and " + num2 + " is " + result);
    }
    
    public static int gcd(int num1, int num2) {
        int gcd = 1;
        int j = 1;

        while (j <= num1 && j <= num2) {
            if (num1 % j == 0 && num2 % j == 0) {
                gcd = j;
            }
            j++;
        }

        return gcd;
    }
}