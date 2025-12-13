
import java.util.Scanner;
class Main
{
public static void main (String[] args) {
    
        Scanner sc=new Scanner(System.in);
        int mangoprice=sc.nextInt();
        int total=sc.nextInt();
        int c=total/3;
        
        System.out.println(total+c);
        System.out.println(mangoprice*total);
    }
}

