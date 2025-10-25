import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1.
        /*System.out.println("1. Numbers from 1 to 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }*/

        // 2.
        /*System.out.print("2. Enter N for sum: ");
        int N = input.nextInt();
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            sum += i;
        }
        System.out.println("Sum of numbers from 1 to " + N + " = " + sum);*/

        // 3.
        /*System.out.println("3. Even numbers from 1 to 50:");
        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }*/

        // 4.
       /* System.out.println("4. Countdown:");
        int count = 10;
        while (count >= 1) {
            System.out.print(count + " ");
            count--;
        }*/

        // 5.
        /*System.out.print("5. Enter a number for multiplication table: ");
        int num = input.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }*/

        // 6.
       /* System.out.print("6. Enter N: ");
        int N = input.nextInt();
        int evenSum = 0;
        int oddSum = 0;
        for (int i = 1; i <= N; i++) {
            if (i % 2 == 0)
                evenSum += i;
            else
                oddSum += i;
        }
        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);*/

        // 7.
       /* System.out.print("7. Enter N for factorial: ");
        int N = input.nextInt();
        long fact = 1;
        for (int i = 1; i <= N; i++) {
            fact *= i;
        }
        System.out.println(N + "! = " + fact);*/

        // 8.
       /* System.out.print("8. Enter a number to reverse: ");
        int number = input.nextInt();
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }
        System.out.println("Reversed number: " + reversed);*/

        // 9.
       /* System.out.print("9. Enter a number to find sum of digits: ");
        int number = input.nextInt();
        int sumDigits = 0;
        while (number != 0) {
            sumDigits += number % 10;
            number /= 10;
        }
        System.out.println("Sum of digits = " + sumDigits);*/

        // 10.
       /* System.out.print("10. Enter a number to check prime: ");
        int number = input.nextInt();
        boolean isPrime = true;

        if (number <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime)
            System.out.println(number + " is a prime number.");
        else
            System.out.println(number + " is not a prime number.");*/

        // 11.
        System.out.println("11. Star Pattern:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        input.close();
    }
}
