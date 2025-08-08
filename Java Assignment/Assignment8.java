public class Assignment8 {
    public static void main(String[] args) {
        int counts[] = new int[10];
        int bonus[] = new int[15];
        for (int i = 0; i < 10; i++){
            counts[i] = 0;
            }

        for (int i = 0; i < 15; i++){
            bonus[i] += 1;
        }
        int bestScores[] = { 5,10,15,20,25 };
        for (int i = 0; i < 5; i++) {
            System.out.println(bestScores[i]);
        }
    }
}