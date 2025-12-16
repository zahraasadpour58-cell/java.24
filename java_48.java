//سوال 48
import java.util.Scanner;
public class java_48{
    public static void main(String[] args)
        {
            Scanner input = new Scanner(System.in);
            System.out.print("enter number : ");
            int n = input.nextInt();
            int p=1;
            while (n>0)
            {
                Z= (n%10) *p;
                n=n/10;
            }
            System.out.println(Z);
        }
    }