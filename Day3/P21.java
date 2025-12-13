import java.util.Scanner;

class P21 {
    public static void main(String[] aStrings) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().toLowerCase().charAt(0);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            System.out.println("vowels");
        else
            System.out.println("consonent");

    }
}