import java.util.Scanner;

class P28 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a + b + c == 180 && a > 0 && b > 0 && c > 0)

            System.out.println("valid");
        // else if (b == c && a == b)
        // System.out.println("isolated");
        else
            System.err.println("not");

    }
}