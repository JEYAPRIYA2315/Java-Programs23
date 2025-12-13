import java.util.Scanner;

class S4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int battery = sc.nextInt();

        if (battery == 100) {

            System.out.println("full");
        } else if (battery < 50) {

            System.out.println("50 consumed");
        } else {
            System.out.println("low");
        }
    }

}
