public class Assignment28 {
    public static void main(String[] args) {
        int x = 1;
        System.out.println("N\t10*N\t100*N\t1000*N");
        for (int i = 1; i <= 5; i++) {
            System.out.printf("%d\t%d\t%d\t%d\n", x, x * 10, x * 100, x * 1000);
            x++;
        }
    }
}