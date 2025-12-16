//سوال81
import java.util.Scanner;
public class java81 {
    public static void main(String[] args)
        {
            Scanner input = new Scanner(System.in);
            System.out.print("enter the number: ");
            int n = input.nextInt();
            int k=0;
            int p=1;
            while(n>0)
            {
                a = n%10;
                if (a!=0)
                {
                    k=k+(a*p);
                    p=p*10;
                }
                n=n/10;
            }
            System.out.print(k);
        }
    }