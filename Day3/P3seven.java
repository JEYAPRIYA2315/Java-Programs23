
import java.util.Scanner;

public class P3seven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = a % 100;
        int d = b % 100;

        if (c == d)
            System.out.println("same");
        else
            System.out.println("not");
    }
}
