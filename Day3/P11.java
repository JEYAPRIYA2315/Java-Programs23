import java.util.Scanner;

public class P11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int c = a % 100;
        if (c % 2 == 0)
            System.out.println("a is even");
        else
            System.out.println("a is odd");
    }

}
