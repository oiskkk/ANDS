public class Main {
    static void mystery(int n) {

        if (n <= 0) return;
        System.out.println(n);
        mystery(n - 2);
        System.out.println(n);
    }
    public static void main(String[] args) {
        int x = 1481;
        mystery(x + 3);
    }
}