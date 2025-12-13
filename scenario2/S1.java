import java.util.Scanner;

class S1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int price = sc.nextInt();
        int discount = sc.nextInt();
        int discountprice = (discount * price) / 100;

        if (price < 1000) {
            int a = (price - discount);
            System.out.println(a);
        } else {
            int b = (price - discountprice);
            System.out.println(b);
        }
    }

}
