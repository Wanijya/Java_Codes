package basic;

import java.util.Scanner;

public class HasNextUse {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        if (sc.hasNextInt()){
            int a = sc.nextInt();
            System.out.println("The number is: " + a);
        }else {
            System.out.println("Please enter a valid number");
        }
    }
}
