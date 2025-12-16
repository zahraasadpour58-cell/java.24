//سوال 24
import java.until.Scanner;
public class java24 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter the number: ");
        int n= input.nextln();
        int c=0;
        for (int x=1 ; x<=n ; x++)
        {
            if (n%x==0)
                c++;
        }
        if (c==2)
            System.out.print("yes");
        else
            system.out.print("No");
    }
}
