package loops;

// yesa number jo apne aak ko squre hone par repet kare last digit ko!!

public class AutomorphicNumber {
    public static void main(String[] args) {
        int n = 25;
        int temp = n;
        int c = 0;
        while (n != 0){
            c++;
            n = n/10;
        }
        n = temp;
        long sq = n * n;
        long lastDigit = sq % (long) Math.pow(10, c);
        System.out.println(lastDigit == n ? "Automorphic" : "Not Automorphic");
    }
}
