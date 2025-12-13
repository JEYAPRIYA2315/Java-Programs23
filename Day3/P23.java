import java.util.Scanner;

class P23 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().toLowerCase().charAt(0);
        if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'z')
            System.out.println("alphabet");
        else
            System.out.println("not");

    }
}