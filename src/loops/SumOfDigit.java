package loops;

// Digit Separation Technique

public class SumOfDigit {
    public static void main(String[] args) {
        int n = 78576;
        int sum = 0;
        while (n != 0){
            int rem = n % 10;
            sum = sum + rem;
            n = n / 10;
        }
        System.out.println("The sum of the digits is: " + sum);
    }
}
