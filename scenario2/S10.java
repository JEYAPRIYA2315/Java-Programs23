import java.util.Scanner;

class S10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        sc.close();
        if (s.equals("red")) {

            System.out.println("stop");
        } else if (s.equals("yellow")) {

            System.out.println("wait");
        } else {
            System.out.println("go");
        }
    }

}
