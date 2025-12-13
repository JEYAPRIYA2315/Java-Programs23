
import java.util.Scanner;

public class P41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        // int b = sc.nextInt();
        // char ch = sc.next().charAt(0);
        switch (a) {
            case 1:
            case 2:
            case 3:
                System.out.println("winter");
            case 4:
            case 5:
            case 6:

                System.out.println("autumn");
                break;
            case 10:
            case 8:
            case 9:
                System.out.println("rainy");
                break;

            default:
                break;
        }
    }
}