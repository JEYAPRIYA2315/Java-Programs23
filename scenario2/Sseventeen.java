import java.util.Scanner;

class Sseventeen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.close();

        int num = sc.nextInt();
        switch (num) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:

                System.out.println("weekday:" + 200);
                break;
            case 6:
            case 8:
                System.out.println("weekend:" + 300);
                break;
            default:
                System.out.println("invalid");
        }
        sc.close();

    }
}
