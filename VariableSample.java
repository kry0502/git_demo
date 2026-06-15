public class VariableSample {
    public static void main(String[] args) {
        String name = "Taro";
        int age = 20;
        final String country = "Japan";
        
        System.out.println("名前: " + name);
        System.out.println("年齢: " + age);
        System.out.println("国: " + country);
        
        age = 21;
        System.out.println("1年後の年齢: " + age);
    }
}