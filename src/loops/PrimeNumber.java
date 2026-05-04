package loops;

public class PrimeNumber {
    public static void main(String[] args) {
        int number = 31;
        int count = 0;
        for (int i = 1; i <= number ; i++) {
            if (number % i == 0) {
                count++;
            }
        }
        System.out.println(count == 2 ? "Prime" : "Not Prime");
    }
}
