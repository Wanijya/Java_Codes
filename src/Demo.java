import java.util.Scanner;

public class Demo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        if (start > end) {
            end = start + end;
            start = end - start;
            end = end - start;
        }
        System.out.println(start + " " + end);
    }
}