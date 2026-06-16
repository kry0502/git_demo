/*public class StringPractice3 {
    public static void main(String[] args) {
        String text = "I love tokyo";

        System.out.println("そのまま: " + text);
        System.out.println("大文字: " + text); // ここを修正して大文字に変換して表示する
    }
}*/

// 修正後

public class StringPractice3 {
    public static void main(String[] args) {
        String text = "I love tokyo";

        System.out.println("そのまま: " + text);
        System.out.println("大文字: " + text.toUpperCase()); // ここを修正して大文字に変換して表示する
    }
}