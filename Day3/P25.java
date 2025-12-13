import java.util.Scanner;

class P25 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().toLowerCase().charAt(0);
        char ch1 = sc.next().charAt(0);
        if (ch == ch1)
            System.out.println("same");
        else
            System.out.println("not");

    }
}