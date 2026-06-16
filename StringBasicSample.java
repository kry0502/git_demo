public class StringBasicSample {
    public static void main(String[] args) {
        String message = "Java Bronze";
        
        int length = message.length();
        char firstChar = message.charAt(0);
        char fifthChar = message.charAt(4);
        
        System.out.println("文字列: " + message);
        System.out.println("文字数: " + length);
        System.out.println("先頭の文字: " + firstChar);
        System.out.println("5文字目の文字: " + fifthChar);
    }
}
