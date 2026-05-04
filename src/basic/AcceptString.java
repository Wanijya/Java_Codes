package basic;

import java.util.Scanner;

public class AcceptString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a age ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter a name ");
        String name = sc.nextLine();

        System.out.println("Hello " + name + ", you are " + age + " years old.");
    }
}