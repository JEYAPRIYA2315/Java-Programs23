
import java.util.Scanner;
class Main
{
public static void main (String[] args) {
    Scanner sc=new Scanner(System.in);
    int l=sc.nextInt();
       int b=sc.nextInt();
       int h=sc.nextInt();

    System.out.println("Area:"+(2*(l*b)+(b*h)+(h*l)));
    System.out.println("volume:"+(l*b*h));
    System.out.println("perimeter"+(4*(l+b+h)));
    
}
}



