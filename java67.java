//سوال67
import java.until.Scanner;
public class java67 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int a = 0;
            for(int x=1; x<=10; x++){
                System.out.print("enter a number " + x + " * ");
                int n = input.nextInt();
                int p = 0;
                p = n;
                int s = 0;
                while(n>0){
                    s = n%10 + s*10;
                    n = n/10;
                }
                if(s==p)
                    a = a+1;
            }
            System.out.println(a);

        }
    }