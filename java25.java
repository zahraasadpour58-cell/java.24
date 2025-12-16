//سوال25
import java.util.Scanner;
public class java25 {
        public static void main(String[] args)
        {
            Scanner input = new Scanner(System.in);
            System.out.print("enter n: ");
            int n=input.nextInt();
            int p=1;
            for (int x=1 ; x<=n ; x++)
                p = p*x;
            System.out.print("n!= "+p);
        }
    }
