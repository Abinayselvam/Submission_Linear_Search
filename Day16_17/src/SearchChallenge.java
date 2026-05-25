import java.util.Arrays;
import java.util.Scanner;

public class SearchChallenge {

    // First Missing Positive Integer
    public int firstMissingPositive(int[] arr) {

        int n = arr.length;
        boolean[] visited =
                new boolean[n + 2];

        for(int num : arr) {

            if(num > 0 &&
                    num <= n + 1) {

                visited[num] = true;
            }
        }

        for(int i = 1;
            i <= n + 1;
            i++) {

            if(!visited[i]) {

                return i;
            }
        }

        return -1;
    }

    // Binary Search
    public int binarySearch(
            int[] arr,
            int target) {

        int left = 0;
        int right =
                arr.length - 1;

        while(left <= right) {

            int mid =
                    left +
                            (right - left) / 2;

            if(arr[mid] == target) {

                return mid;
            }

            if(arr[mid] < target) {

                left = mid + 1;
            }
            else {

                right = mid - 1;
            }
        }

        return -1;
    }

    // Sort Method
    public void sortArray(int[] arr) {

        Arrays.sort(arr);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "Enter array size:"
        );

        int size = sc.nextInt();

        int[] arr =
                new int[size];

        System.out.println(
                "Enter elements:"
        );

        for(int i = 0;
            i < size;
            i++) {

            arr[i] =
                    sc.nextInt();
        }

        SearchChallenge search =
                new SearchChallenge();

        // Linear Search Part
        int missing =
                search.firstMissingPositive(
                        arr
                );

        System.out.println(
                "First Missing Positive: "
                        + missing
        );

        // Sort array
        search.sortArray(arr);

        System.out.println(
                "Enter target to search:"
        );

        int target =
                sc.nextInt();

        int index =
                search.binarySearch(
                        arr,
                        target
                );

        if(index != -1) {

            System.out.println(
                    "Target Found at Index: "
                            + index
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