package conditionals;

public class ShopDiscount {
    public static void main(String[] args) {
        int amt = 8000;

        double finalAmount = 0.0;
        if (amt >= 0 && amt <= 5000) {
            finalAmount = amt;
        } else if (amt > 5000 && amt <= 7000) {
            finalAmount = amt * 0.95;
        } else if (amt > 7000 && amt <= 9000) {
            finalAmount = amt * 0.9;
        } else if (amt > 9000) {
            finalAmount = amt * 0.8;
        }
        System.out.println("Total Amount after discount: " + finalAmount);
    }
}
