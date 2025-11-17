import java.util.Scanner;

public class task7 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        /*
            1 c
            2 c
            3 c
            4 b
            5 c
            6 b
            7 c
            8 d
            9 c
            10 c
            11 b
            12 b
            13 b
            14 b
            15 c
            16 b
            17 b
            18 b
            19 c
            20 b


        */

        /*System.out.print("Enter your age: ");

        int number = input.nextInt();
        input.nextLine();
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        if(number < 18) {
            System.out.print("Access denied " + name);
        }
        else {
            System.out.print("Welcome " + name);
        }
        */



        System.out.print("number ");
        int number = input.nextInt();
        task7 obj = new task7();

        System.out.println(obj.sumToN(number));


    }

    public int sumToN(int n){
        int sum = 0;
        while(n>0){
            sum+=n;
            n--;
        }
        return sum;
    }

}
