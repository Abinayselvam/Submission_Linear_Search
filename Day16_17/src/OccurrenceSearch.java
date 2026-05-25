import java.util.Scanner;

public class OccurrenceSearch {

    public int findFirst(
            int[] arr,
            int target) {

        int left = 0;
        int right = arr.length - 1;

        int result = -1;

        while(left <= right) {

            int mid =
                    left +
                            (right - left) / 2;

            if(arr[mid] == target) {

                result = mid;

                right = mid - 1;
            }

            else if(arr[mid] < target) {

                left = mid + 1;
            }

            else {

                right = mid - 1;
            }
        }

        return result;
    }

    public int findLast(
            int[] arr,
            int target) {

        int left = 0;
        int right = arr.length - 1;

        int result = -1;

        while(left <= right) {

            int mid =
                    left +
                            (right - left) / 2;

            if(arr[mid] == target) {

                result = mid;

                left = mid + 1;
            }

            else if(arr[mid] < target) {

                left = mid + 1;
            }

            else {

                right = mid - 1;
            }
        }

        return result;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "Enter array size:"
        );

        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println(
                "Enter sorted elements:"
        );

        for(int i = 0; i < size; i++) {

            arr[i] = sc.nextInt();
        }

        System.out.println(
                "Enter target element:"
        );

        int target = sc.nextInt();

        OccurrenceSearch search =
                new OccurrenceSearch();

        int first =
                search.findFirst(
                        arr,
                        target
                );

        int last =
                search.findLast(
                        arr,
                        target
                );

        System.out.println(
                "First Occurrence: "
                        + first
        );

        System.out.println(
                "Last Occurrence: "
                        + last
        );

        sc.close();
    }
}