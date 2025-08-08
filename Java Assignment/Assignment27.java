public class Assignment27 {
    static void array_1d() {
        int arr[] = { 1, 2, 3, 4, 5 };
        int arrlength = arr.length;
        System.out.println("Array length is: " + arrlength);
        System.out.println("1d ARRAY: ");
        for (int i = 0; i < arrlength; i++) {
            System.out.printf("arr[%d]=%d\n", i, arr[i]);
        }
    }

    static void array_2d() {
        int arr[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.println("2d ARRAY: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.printf("arr[%d][%d]=%d\n", i, j, arr[i][j]);
            }
        }
    }

    static void array_multi() {
        int[][][] arr = { { { 1, 2 }, { 3, 4 } }, { { 5, 6 }, { 7, 8 } } };
        System.out.println("3d ARRAY: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.printf("arr[%d][%d][%d]=%d\n", i, j, k, arr[i][j][k]);
                }
            }
        }
    }

    public static void main(String[] args) {
        array_1d();
        array_2d();
        array_multi();
    }
}