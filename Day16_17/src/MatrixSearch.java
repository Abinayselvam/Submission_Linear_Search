import java.util.Scanner;

public class MatrixSearch {

    public boolean searchMatrix(
            int[][] matrix,
            int target) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int left = 0;
        int right =
                rows * cols - 1;

        while(left <= right) {

            int mid =
                    left +
                            (right - left) / 2;

            int row =
                    mid / cols;

            int col =
                    mid % cols;

            int value =
                    matrix[row][col];

            if(value == target) {

                return true;
            }

            if(value < target) {

                left = mid + 1;
            }
            else {

                right = mid - 1;
            }
        }

        return false;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "Enter number of rows:"
        );

        int rows = sc.nextInt();

        System.out.println(
                "Enter number of columns:"
        );

        int cols = sc.nextInt();

        int[][] matrix =
                new int[rows][cols];

        System.out.println(
                "Enter matrix elements:"
        );

        for(int i = 0; i < rows; i++) {

            for(int j = 0; j < cols; j++) {

                matrix[i][j] =
                        sc.nextInt();
            }
        }

        System.out.println(
                "Enter target value:"
        );

        int target =
                sc.nextInt();

        MatrixSearch search =
                new MatrixSearch();

        boolean found =
                search.searchMatrix(
                        matrix,
                        target
                );

        if(found) {

            System.out.println(
                    "Target Found"
            );
        }
        else {

            System.out.println(
                    "Target Not Found"
            );
        }

        sc.close();
    }
}