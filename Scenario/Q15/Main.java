import java.util.Scanner;
class Main
{
public static void main (String[] args) {
    
       Scanner sc=new Scanner(System.in);
       int a=sc.nextInt();
       int n2000=a/2000;
       a%=2000;
       int n500=a/500;
       a%=500;
       int n100=a/100;
       a%=100;
       
           System.out.println("2000 Notes:"+n2000);
           System.out.println("500 Notes:"+n500);
           System.out.println("100 Notes:"+n100);
       
    }
}