public class task6 {
    public static void main(String[] args) {
        task6 t = new task6();


      /*  t.printGetting();


        System.out.println("Add: " + t.add(5, 7));


        System.out.println("Is Even (4): " + t.isEven(4));
        System.out.println("Is Even (9): " + t.isEven(9));


        t.printTable(5);


        System.out.println("Max of 8 and 10: " + t.max(8, 10));


        System.out.println("Is Prime (7): " + t.isPrime(7));
        System.out.println("Is Prime (10): " + t.isPrime(10));


        System.out.println("Factorial of 5: " + t.factorial(5));


        int[] nums = {1, 2, 3, 4, 5};
        System.out.println("Sum of array: " + t.sumArray(nums));


        System.out.println("Reverse of 'java': " + t.reverseString("java"));


        System.out.println("Count vowels in 'hello world': " + t.countVowels("hello world"));


        System.out.println("Is palindrome 'level': " + t.isPalindrome("level"));
        System.out.println("Is palindrome 'hello': " + t.isPalindrome("hello"));


        System.out.println("Area of rectangle (5, 10): " + t.area(5, 10));
        System.out.println("Area of square (6): " + t.area(6));


        System.out.println("Average: " + t.average(5, 10, 15, 20));*/


        System.out.println("Celsius 25 to Fahrenheit: " + t.celsiusToFahrenheit(25));
    }

    public void printGetting() {
        System.out.println("Hello Welcome to java");
    }
    public int add(int a, int b) {
        return a + b;
    }
    public boolean isEven(int number){
        if(number % 2 == 0){
            return true;
        }
        else {
            return false;
        }
    }

    public void printTable(int n){
        for(int i = 1; i <= 10; i++){
            System.out.println(n + " * " + i + " = " + n*i);
        }
    }
    public int max(int a, int b){
        if(a > b){
            return a;
        }
        else if (b > a){
            return b;
        }
        else {
            return 0;
        }
    }
    public boolean isPrime(int number){
        if(number <= 1){
            return false;
        }
        for(int i = 2; i <= number / 2; i++){
            if(number % i == 0){
                return false;
            }
        }
        return true;
    }

    public int factorial(int n){
        if(n == 0){
            return 1;
        }
        return n * factorial(n - 1);
    }
    public int sumArray(int[] array){
        int sum = 0;
        for(int i = 0; i < array.length; i++){
            sum += array[i];
        }
        return sum;
    }

   public String reverseString(String str){
        String reversed = "";
        for(int i = str.length() - 1; i >= 0; i--){
            reversed += str.charAt(i);
        }
        return reversed;
    }

    public int countVowels(String str){
        int count = 0;
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u'){
                count++;
            }
        }
        return count;
    }
    public boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public int area(int a, int b){
        return a * b;
    }
    public int area(int a){
        return a * a;
    }
    public int average(int... numbers){
        int sum = 0;
        for(int i = 0; i < numbers.length; i++){
            sum += numbers[i];
        }
        return sum / numbers.length;
    }
    public float celsiusToFahrenheit(float celsius){
        return (celsius * 9/5) + 32;
    }
}

