package loops;

public class StrongNumber {
    public static void main(String[] args) {
        int n = 145;
        int sum = 0;
        int temp = n;
        while (n != 0){
            int lastDigit = n % 10;
            int fact = 1;
            for (int i = 1; i <= lastDigit ; i++) {
                fact *= i;
            }
            System.out.println(fact);
            sum = sum + fact;
            n = n / 10;
        }
        System.out.println(temp == sum ? "Strong" : "Not Strong");
    }
}
