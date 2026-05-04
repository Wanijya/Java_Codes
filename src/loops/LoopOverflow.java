package loops;

// This is not infinite loop, it will run 256 times and then stop because of byte overflow

public class LoopOverflow {
    public static void main(String[] args) {
        byte i = 0;
        for (i = 0; i <= 1 ; i--) {
            System.out.println("Hello");
        }
        System.out.println("Loop ended " + i);
    }
}
