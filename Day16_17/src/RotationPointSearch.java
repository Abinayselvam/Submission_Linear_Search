import java.util.Scanner;

public class RotationPointSearch {

    public int findRotationPoint(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while(left < right) {

            int mid =
                    left +
                            (right - left) / 2;

            if(arr[mid] > arr[right]) {

                left = mid + 1;
            }
            else {

                right = mid;
            }
        }

        return left;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "Enter array size:"
        );

        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println(
                "Enter sorted rotated elements:"
        );

        for(int i = 0; i < size; i++) {

            arr[i] = sc.nextInt();
        }

        RotationPointSearch search =
                new RotationPointSearch();

        int index =
                search.findRotationPoint(arr);

        System.out.println(
                "Rotation Point Index: "
                        + index
        );

        System.out.println(
                "Smallest Element: "
                        + arr[index]
        );

        sc.close();
    }
}