import java.util.Scanner;

public class Main {

    static long count1 = 0;
    static long count2 = 0;

    // a^n = a * a^(n-1) hard btw
    static long powerSlow(long a, long n, long m) {
        count1++;

        if (n == 0) {
            return 1;
        }
        return (a * powerSlow(a, n - 1, m)) % m;
    }
    // squaring easy one
    static long powerFast(long a, long n, long m) {
        count2++;

        if (n == 0) {
            return 1;
        }

        long half = powerFast(a, n / 2, m);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        long a = input.nextLong();
        long n = input.nextLong();
        long m = input.nextLong();

        count1 = 0;
        long answer1 = powerSlow(a, n, m);
        System.out.println(answer1);
        System.out.println("Calls of slow method: " + count1);

        count2 = 0;
        long answer2 = powerFast(a, n, m);
        System.out.println(answer2);
        System.out.println("Calls of fast method: " + count2);
    }
}