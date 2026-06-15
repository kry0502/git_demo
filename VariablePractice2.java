public class VariablePractice2 {
    public static void main(String[] args) {
        int score = 60;
        final int maxScore = 100;
        
        System.out.println("現在のスコア: " + score);

        score = 80;
        System.out.println("現在のスコア: " + score);

        System.out.println("最大スコア: " + maxScore);
    }
}
