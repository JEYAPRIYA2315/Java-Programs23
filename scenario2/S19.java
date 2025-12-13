import java.util.Scanner;

class S19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = sc.nextInt();
        int used = sc.nextInt();
        int mb = total * 1000;
        int mb1 = used * 1000;
        int d = mb - mb1;
        int c = d / 2;
        if (d == total)
            System.out.println("over");
        else if (d == c)

            System.out.println("50 consumed");
        else
            System.out.println("alert");

    }

}
