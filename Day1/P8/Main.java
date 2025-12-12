
import java.util.Scanner;
    class Main
    {
        public static void main(String[]args)
        {
            Scanner sc=new Scanner(System.in);
            int s=sc.nextInt();
            String octal=Integer .toOctalString(s);
            System.out.printf(octal);
        }
    }

