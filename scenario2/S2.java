import java.util.Scanner;

class S2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age > 18) {

            System.out.println("Right to vote");
        } else {

            System.out.println("not able");
        }
    }

}
