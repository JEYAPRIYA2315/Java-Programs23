import java.util.Scanner;

class S12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        if (a < 10) {

            System.out.println("cold");
        } else if (a > 10) {

            System.out.println("pleasant");
        } else if (a < 15) {
            System.out.println("heatwave");
        } else {
            System.out.println("hot");
        }
    }

}
