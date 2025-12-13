
import java.util.Scanner;

class Sseven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int elect = sc.nextInt();

        if (elect <= 100) {

            System.out.println("free");
        } else if (elect <= 101 && elect >= 300) {

            System.out.println(elect * 5);
        } else if (elect > 300) {
            System.out.println(elect * 10);
        } else {
            System.out.println(elect * 10 + 100);
        }

    }

}
