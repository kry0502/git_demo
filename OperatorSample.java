public class OperatorSample {
    public static void main(String[] args) {
      int a =10;
      int b = 3;
      
    //   算術演算子の使用例
    int sum = a + b;
    int diff = a - b;
    int product = a * b;
    int quotient = a / b;
    int remainder = a % b;
    int precedence1 = 2 + 3 * 4;
    int precedence2 = (2 + 3) * 4;
    
    System.out.println("--- 算術演算子の確認 ---");
    System.out.println("a + b = " + sum);
    System.out.println("a - b = " + diff);
    System.out.println("a * b = " + product);
    System.out.println("a / b = " + quotient);
    System.out.println("a % b = " + remainder);
    System.out.println("2 + 3 * 4 = " + precedence1);
    System.out.println("(2 + 3) * 4 = " + precedence2);
    }
}

