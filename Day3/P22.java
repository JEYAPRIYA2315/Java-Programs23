
import java.util.Scanner;

class P22 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().toLowerCase().charAt(0);
        if (ch >= 'A' && ch <= 'z')
            System.out.println("lower");
        else if (ch >= 'a' && ch <= 'z')
            System.out.println("upper");
        else if (ch >= '1' && ch <= '9')
            System.out.println("digit");
        else
            System.out.println("special");

    }
}