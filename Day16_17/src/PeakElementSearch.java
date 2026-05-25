import java.util.Scanner;

public class PeakElementSearch {

    public int findPeak(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while(left < right) {

            int mid =
                    left +
                            (right - left) / 2;

            if(arr[mid] < arr[mid + 1]) {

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
                "Enter elements:"
        );

        for(int i = 0; i < size; i++) {

            arr[i] = sc.nextInt();
        }

        PeakElementSearch search =
                new PeakElementSearch();

        int peakIndex =
                search.findPeak(arr);

        System.out.println(
                "Peak Element Index: "
                        + peakIndex
        );

        System.out.println(
                "Peak Element: "
                        + arr[peakIndex]
        );

        sc.close();
    }
}