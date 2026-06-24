import java.util.Scanner;

public class add_squarematrix {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size;
        System.out.println("Enter the size of matrix");
        size = sc.nextInt();
        int mat1[][] = new int[size][size];
        int mat2[][] = new int[size][size];
        System.out.println("Enter the values for matrix 1");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                mat1[i][j] = sc.nextInt();

            }
        }
        System.out.println("MATRIX1");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(mat1[i][j] +" ");

            }
            System.out.println();
        }

        System.out.println("Enter the values for matrix 2");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                mat2[i][j] = sc.nextInt();

            }
        }
        System.out.println("MATRIX 2");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(mat2[i][j] +" ");

            }
            System.out.println();
        }

        int add[][] = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                add[i][j] = mat1[i][j] + mat2[i][j];


            }
        }

            System.out.println("Addition of two matrices");
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    System.out.print(add[i][j] +" ");

                }
                System.out.println();
            }



    }
}


//calculations in a matrix
//1.element wise (contains 2 matrices)
//2.Scalar/broadcasting(x into all the num)(contains one matrix)
//3.Self(calculation in their own)