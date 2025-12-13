import java.util.Scanner;

public class P12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int c = a % 10;
        if (c % 2 == 0)
            System.out.println("a is even");
        else
            System.out.println("a is odd");
    }

}
