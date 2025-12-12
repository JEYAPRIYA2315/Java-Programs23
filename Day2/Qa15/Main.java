
import java.util.Scanner;
class Main
{
public static void main (String[] args) {
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt();
       //int b=sc.nextInt();
       int h=sc.nextInt();

    System.out.println("Area:"+(2*3.14*r*h));
    System.out.println("Total area:"+(2*3.14*r*(r+h)));
    System.out.println("volume"+(3.14*r*r*h));
    
}
}




