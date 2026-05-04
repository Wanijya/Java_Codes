package basic;

import java.util.Scanner;

public class ReadChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a gender m/f");
        char gender = sc.nextLine().charAt(0);
        System.out.println("The gender is: " + gender);
    }
}
