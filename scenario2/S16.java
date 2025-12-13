import java.util.Scanner;

class S16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        sc.close();
        if (s.length() >= 10)
            System.out.println("valid");
        else

            System.out.println("not");

    }
}
