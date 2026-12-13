import java.util.Scanner;

public class Main {

    static long callCount = 0;

    static void makeBinary(char[] word, int position) {
        callCount++;
        if (position == word.length) {
            System.out.println(new String(word));
            return;
        }
        word[position] = '0';
        makeBinary(word, position + 1);

        word[position] = '1';
        makeBinary(word, position + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        char[] word = new char[n];
        callCount = 0;

        makeBinary(word, 0);

        System.out.println("Number of calls: " + callCount);
    }
}