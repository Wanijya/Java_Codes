package loops;

public class Demo {
    public static void main(String[] args) {
        int i;
        for (i = 100; i >= 1; i = i/10) {
            System.out.println(i);
        }
        System.out.println("i = " + i);
    }
}
