package basic;

import java.util.Scanner;

public class AcceptNumberPrint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a fist number : ");
        int a = sc.nextInt();
        System.out.println("Fist number is: " + a);
        System.out.print("Enter a second number : ");
        int b = sc.nextInt();
        System.out.println("Second Number is: " + b);
        System.out.println("The sum of " + a + " and " + b + " is: " + (a + b));
    }
}
