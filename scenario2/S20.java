import java.util.Scanner;

class S20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int speed = sc.nextInt();
        sc.close();
        if (speed >= 100) {

            System.out.println("over speed");
        } else {

            System.out.println("not");
        }
    }
}
