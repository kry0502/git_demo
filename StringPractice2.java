/*public class StringPractice2 {
    public static void main(String[] args) {
        String text = 'Hello';

        System.out.println("長さ: " + text.length);
        System.out.println("先頭: " + text.charAt(1));
    }
}*/

// 修正後

public class StringPractice2 {
    public static void main(String[] args) {
        String text = "Hello";

        System.out.println("長さ: " + text.length());
        System.out.println("先頭: " + text.charAt(0));
    }
}