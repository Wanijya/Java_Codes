package loops;

import java.math.BigInteger;

public class FactorialWithBigInt {
    public static void main(String[] args) {
        int n = 16;
        BigInteger factorial = new BigInteger("1");
        for (int i = 1; i <= n; i++) {
            factorial = factorial.multiply(new BigInteger(Integer.toString(i)));
            System.out.println("Factorial of " + i + " is: " + factorial);
        }
        System.out.println("The factorial of " + n + " is: " + factorial);
    }
}
