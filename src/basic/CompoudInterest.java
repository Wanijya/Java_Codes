package basic;

import java.util.Scanner;

public class CompoudInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principal amount, rate of interest, and time period");
        double p = sc.nextDouble(), r = sc.nextDouble();
        int t = sc.nextInt();
        double ci = p * Math.pow(1 + (r/100.0), t);
        System.out.println("Compound Interest is " + ci);
    }
}
