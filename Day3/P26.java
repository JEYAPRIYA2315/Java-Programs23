import java.util.Scanner;

class P26 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a == b && b == c && c == a)

            System.out.println("equilateral");
        else if (b == c && a == b)
            System.out.println("isolated");
        else
            System.err.println("scalene");

    }
}