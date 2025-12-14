public class DiamondPattern {

    public static void main(String[] args) {
        int n = 4;

        for (int i = 1; i <= n; i++) {
            printLine(n, i);
        }
        for (int i = n - 1; i >= 1; i--) {
            printLine(n, i);
        }
    }

    static void printLine(int n, int i) {
        for (int space = 0; space < n - i; space++) {
            System.out.print(" ");
        }
        for (int star = 0; star < 2 * i - 1; star++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
