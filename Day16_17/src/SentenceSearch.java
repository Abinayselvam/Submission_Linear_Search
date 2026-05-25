import java.util.Scanner;

public class SentenceSearch {
    public  static String sentenceSearch(
            String[] sentences,
            String targetWord) {

        for(int i = 0; i < sentences.length; i++) {

            if(sentences[i]
                    .toLowerCase()
                    .contains(
                            targetWord.toLowerCase()
                    )) {

                return sentences[i];
            }
        }

        return "Not Found";
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "Enter number of sentences:"
        );

        int n = Integer.parseInt(
                sc.nextLine()
        );

        String[] sentences =
                new String[n];

        System.out.println(
                "Enter sentences:"
        );

        for(int i = 0; i < n; i++) {

            sentences[i] =
                    sc.nextLine();
        }

        System.out.println(
                "Enter word to search:"
        );

        String target =
                sc.nextLine();

        SentenceSearch search =
                new SentenceSearch();

        String result =
                sentenceSearch(
                        sentences,
                        target
                );

        System.out.println(
                "Result: " + result
        );

        sc.close();
    }
}

