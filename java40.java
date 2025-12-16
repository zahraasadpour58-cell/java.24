//سوال 40
public class java40 {
    public static void main(String[] args)
        {
            int p=0;
            int x=1;
            while(p<50)
            {
                int c=0;
                for (int z=1 ; z<=x ; z++)
                {
                    if (x%z==0)
                        c++;
                } // end of for
                if (c==2)
                    p++;
                x++;
            }
            System.out.print("50 omin adad avval ="+(x-1));
        }
    }
