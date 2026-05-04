package basic;

import java.util.Scanner;

public class AreaPerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the width and length");
        double w = sc.nextDouble();
        double l = sc.nextDouble();
        int area = (int) (w * l);
        int peri = (int) (2 * (w + l));
        System.out.println("Area is " + area + "\nPerimeter is " + peri);
    }
}
