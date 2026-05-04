package loops;

public class DigitSeparationTechnique {
    public static void main(String[] args) {
        int n = 78576;
        while (n != 0){
            int rem = n % 10;
            // Task with rem;
            n = n / 10;
        }
    }
}
