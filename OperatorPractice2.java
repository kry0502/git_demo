/*public class OperatorPractice2 {
    public static void main(String[] args) {
        int price = 1200;
        int tax = 10;
        
        int totalPrice = (price + price) * tax / 100;
        System.out.println("税込価格: " + totalPrice);
    }
}*/

// 修正後

public class OperatorPractice2 {
    public static void main(String[] args) {
        int price = 1200;
        int tax = 10;
        
        int totalPrice = price + (price * tax / 100);
        System.out.println("税込価格: " + totalPrice);
    }
}