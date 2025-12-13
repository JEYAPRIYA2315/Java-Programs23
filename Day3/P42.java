
import java.util.Scanner;

public class P42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 10000;

        // int b = sc.nextInt();
        // char ch = sc.next().charAt(0);
        System.out.println("1.check balance");
        System.out.println("2.deposit");
        System.out.println("3.withdraw");
        System.out.println("4.exit");
        int a = sc.nextInt();
        switch (a) {
            case 1:
                System.out.println("check balance=" + balance);
                break;

            case 2:
                System.out.println("deposit:");
                int deposit = sc.nextInt();
                deposit += balance;
                System.out.println("deposit=" + deposit);
                break;
            case 3:
                System.out.println("withdraw");
                int withdraw = sc.nextInt();
                withdraw -= balance;
                System.out.println("balance" + withdraw);

                break;
            case 4:
                System.out.println("exit");
                break;

            // case :
            // System.out.println(a % b);
            // break;

            default:
                break;
        }
    }
}