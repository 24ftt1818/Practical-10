import java.util.Scanner;

public class IsPalindromeReverse {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        int number = (int) (100 + Math.random() * 900);

        System.out.print("Enter the reverse of " + number + ": ");
        int userReverse = input.nextInt();

        while (userReverse < 100 || userReverse > 999) {
            System.out.print("Please enter a 3-digit reverse number of " + number + ": ");
            userReverse = input.nextInt();
        }

        int reversedNumber = reverse(number);

        boolean isPalin = isPalindrome(userReverse, reversedNumber);

        System.out.println("The digit " + userReverse + " is palindrome of " + number + " is " + isPalin + ".");

        System.out.println("");
    }

    public static int reverse(int number) {
        int reverse = 0;
        while (number != 0) {
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number /= 10;
        }
        return reverse;
    }

    public static boolean isPalindrome(int userInput, int reversedGenerated) {
        return userInput == reversedGenerated;
    }
}
