
import java.util.Scanner;

public class P36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = a % 100;
        while (a >= 100) {
            a /= 10;
        }
        int d = a;

        if (c == d)
            System.out.println("same");
        else
            System.out.println("not");
    }
}
