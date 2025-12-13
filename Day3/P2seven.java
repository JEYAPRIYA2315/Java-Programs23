import java.util.Scanner;

class P2seven {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int x = a * a;
        int y = b * b;

        int z = c * c;

        if (x + y == z || y + z == x || x + z == y)

            System.out.println("right");
        // else if (b == c && a == b)
        // System.out.println("isolated");
        else
            System.err.println("not");

    }
}