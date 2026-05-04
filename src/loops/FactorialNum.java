package loops;

public class FactorialNum {
    public static void main(String[] args) {
        int n = 8;
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
            System.out.println("Factorial of " + i + " is: " + factorial);
        }
        System.out.println("The factorial of " + n + " is: " + factorial);
    }
}
