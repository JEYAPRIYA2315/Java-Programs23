import java.util.Scanner;

class P24 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().toLowerCase().charAt(0);
        if (ch >= '1' && ch <= '9')
            System.out.println("number");
        else
            System.out.println("not");

    }
}