//سوال 41
public class java41 {
    public static void main(String[] args)
        {
            long A=1;
            long B=1;
            long C=0;
            int k=2;
            while(k<50)
            {
                C=A+B;
                System.out.print(C);
                k++;
                A=B;
                B=C;
            }
        }
    }