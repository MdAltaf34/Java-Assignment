class Operation {
    int mat1[][], mat2[][];
    int res[][] = new int[3][3];

    Operation(int mat1[][], int mat2[][]) {
        this.mat1 = mat1;
        this.mat2 = mat2;
    }

    void add() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                res[i][j] = mat1[i][j] + mat2[i][j];
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%d ", res[i][j]);
            }
            System.out.println();
        }
    }

    void multiply() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                res[i][j] = 0;
                for (int k = 0; k < 3; k++) {
                    res[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }
        System.out.println("After Multiplying: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%d ", res[i][j]);
            }
            System.out.println();
        }
    }
}

public class Assignment26 {
    public static void main(String[] args) {
        int mat1[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int mat2[][] = { { 10, 11, 12 }, { 13, 14, 15 }, { 16, 17, 18 } };
        Operation op = new Operation(mat1, mat2);
        op.add();
        op.multiply();
    }
}