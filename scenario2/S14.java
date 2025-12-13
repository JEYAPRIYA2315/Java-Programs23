import java.util.Scanner;

class S14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        sc.close();
        if (age < 5) {

            System.out.println("free");
        } else if (age > 5 && age < 60) {

            System.out.println("adult" + "Ruppee" + 50);
        } else {
            System.out.println("senior citizen" + 100);
        }
    }

}
