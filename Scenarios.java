public class Scenarios {
    // Username: Gatmandor - Scenario 0
  /*  public static long factorial(int n) {
        if (n == 0) // Base Case
            return 1;
        else
            return n * factorial(n - 1); // recursive call
    }

    public static void main(String[] args) {
        int num = 4;
        System.out.println("Factorial of " + num + " = " + factorial(num));
    }
     // Scenario 1
    public static int sumDigits(int n) {
        n = Math.abs(n);
        if (n < 10)
            return n;
        else
            return (n % 10) + sumDigits(n / 10); // son basamak + geri kalanın toplamı
    }

    public static void main(String[] args) {
        int number = 305;
        int result = sumDigits(number);
        System.out.println("Sum of digits of " + number + " = " + result);
    }
    // Scenario 2
    public static long power(long base, int exp) {
        if (exp == 0)
            return 1;
        else
            return base * power(base, exp - 1);
    }

    public static void main(String[] args) {
        long base = 3;
        int exp = 4;
        System.out.println(base + "^" + exp + " = " + power(base, exp));
    }
   */
    // Bonus
    public static int fib(int n) {
        if (n == 0) // base case 1
            return 0;
        else if (n == 1) // base case 2
            return 1;
        else
            return fib(n - 1) + fib(n - 2); // recursive case
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("fib(" + n + ") = " + fib(n));
    }
}
