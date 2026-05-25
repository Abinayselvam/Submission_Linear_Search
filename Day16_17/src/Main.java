import java.util.Scanner;

public class Main {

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