
import java.util.Scanner;

public class P40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        // int b = sc.nextInt();
        // char ch = sc.next().charAt(0);
        switch (a) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("weekday");
                break;
            case 6:
            case 8:
                System.out.println("weekend");
                break;

            default:
                break;
        }
    }
}