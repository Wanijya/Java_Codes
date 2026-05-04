package loops;

// Sum of the Digit Until number become single Digit!!

public class SingleDigit {
    public static void main(String[] args) {
        int n = 7852;
        while (n > 9){
            int sum = 0;
            while (n != 0){
                int lastDigit = n % 10;
                sum += lastDigit;
                n = n / 10;
            }
            n = sum;
        }
        System.out.println(n);
    }
}
