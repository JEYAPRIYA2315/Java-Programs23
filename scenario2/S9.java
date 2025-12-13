import java.util.Scanner;

class S9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 10000;
        int withdraw = sc.nextInt();
        sc.close();
        int last = withdraw % 100;
        if (withdraw <= balance && last == 0) {
            System.out.println("valid");
        } else {
            System.out.println("not");
        }
    }
}
