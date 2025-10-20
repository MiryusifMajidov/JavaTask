import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = {-23,12,20,11,34,55,-22,-19,55,582,11};

        /*int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];

        }
        System.out.println(sum);*/


       /* int max = numbers[0];
        int min = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);*/

      /*  int countEven = 0;
        int countOdd = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                countEven++;
            }
            else {
                countOdd++;
            }
        }
        System.out.println("Count even: " + countEven);
        System.out.println("Count odd: " + countOdd);*/

        /*int[] reverse = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            reverse[i] = numbers[numbers.length - i - 1];
        }*/

        /*System.out.println("Enter a number: ");
        int number = input.nextInt();
        boolean found = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == number) {
                found = true;
                break;
            }
        }
        System.out.println(found);*/


        int[] newArray = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            newArray[i] = numbers[i];
        }
        for (int i = 0; i < newArray.length; i++) {
            System.out.println(newArray[i]);
        }
    }
}
