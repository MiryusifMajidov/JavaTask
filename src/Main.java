import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /*
        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        if (num % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");*/


       /*
        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        if (num > 0)
            System.out.println("Positive");
        else if (num < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");*/


       /* System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();

        if (a > b)
            System.out.println(a + " is larger");
        else if (b > a)
            System.out.println(b + " is larger");
        else
            System.out.println("Both are equal");*/

        /*System.out.print("Enter your score (0–100): ");
        int score = input.nextInt();

        if (score >= 50)
            System.out.println("Pass");
        else
            System.out.println("Fail");*/

        /*System.out.print("Enter a year: ");
        int year = input.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
            System.out.println("Leap year");
        else
            System.out.println("Not a leap year");*/


        /*System.out.print("Enter your score (0–100): ");
        int score = input.nextInt();

        if (score >= 90)
            System.out.println("Grade: A");
        else if (score >= 80)
            System.out.println("Grade: B");
        else if (score >= 70)
            System.out.println("Grade: C");
        else if (score >= 60)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");*/


        /*System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();
        System.out.print("Enter third number: ");
        int c = input.nextInt();

        int largest = a;

        if (b > largest)
            largest = b;
        if (c > largest)
            largest = c;

        System.out.println("Largest number is: " + largest);*/

        /*System.out.print("Enter first number: ");
        double a = input.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = input.next().charAt(0);
        System.out.print("Enter second number: ");
        double b = input.nextDouble();

        switch (op) {
            case '+':
                System.out.println("Result: " + (a + b));
                break;
            case '-':
                System.out.println("Result: " + (a - b));
                break;
            case '*':
                System.out.println("Result: " + (a * b));
                break;
            case '/':
                if (b != 0)
                    System.out.println("Result: " + (a / b));
                else
                    System.out.println("Cannot divide by zero!");
                break;
            default:
                System.out.println("Invalid operator");
        }*/


       /* System.out.print("Enter number (1–7): ");
        int day = input.nextInt();

        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid number");
        }*/


        System.out.print("Enter total purchase amount: ");
        double total = input.nextDouble();

        double discount = 0;

        if (total >= 1000)
            discount = total * 0.20;
        else if (total >= 500)
            discount = total * 0.10;

        double finalAmount = total - discount;

        System.out.println("Discount: " + discount);
        System.out.println("Final amount to pay: " + finalAmount);
    }
}
