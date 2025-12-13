import java.util.Scanner;

class P33 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        if (a == c && b == d)

            System.out.println("rectangle");
        // else if (b == c && a == b)
        // System.out.println("isolated");
        else
            System.err.println("not");

    }
}