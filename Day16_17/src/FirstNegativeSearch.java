import java.util.Scanner;

public class FirstNegativeSearch {
    public int findFirstNegative(int[] arr) {

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] < 0) {

                return i;
            }
        }

        return -1;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");

        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter elements:");

        for(int i = 0; i < size; i++) {

            arr[i] = sc.nextInt();
        }

        FirstNegativeSearch search =
                new FirstNegativeSearch();

        int result =
                search.findFirstNegative(arr);

        if(result != -1) {

            System.out.println(
                    "First negative number found at index: "
                            + result
            );
        }
        else {

            System.out.println(
                    "No negative number found."
            );
        }

        sc.close();
    }
}
