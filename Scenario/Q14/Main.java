
import java.util.Scanner;
class Main
{
public static void main (String[] args) {
    
        Scanner sc=new Scanner(System.in);
        int penprice=sc.nextInt();
        int total=sc.nextInt();
        int c=total/5;
        int e=total%5;
        int d=c*3;
        int f=d+e;
    System.out.println(f);
        System.out.println(f*penprice);
    }
}

