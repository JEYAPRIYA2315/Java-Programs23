import java.util.Scanner;

class S6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mark = sc.nextInt();

        if (mark > 35) {

            System.out.println("pass");
        } // else if (battery < 50) {

        // System.out.println("50 consumed");
        // }
        else {
            System.out.println("fail");
        }
    }

}
