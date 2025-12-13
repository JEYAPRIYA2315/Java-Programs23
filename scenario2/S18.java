
import java.util.Scanner;

class S18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int elect = sc.nextInt();

        if (elect <= 1000) {

            System.out.println("free");
        } else if (elect >= 2000) {

            System.out.println(elect * 5);
        } else if (elect > 2000) {
            System.out.println(elect * 10);
        } else {
            System.out.println(elect * 10 + 100);
        }

    }

}
