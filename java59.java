import java.util.Scanner;
public class java59 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = input.nextInt();
            int s = 2;
            while (n > 1) {
                int k = 0;
                while (n % s == 0) {
                    n = n / s;
                    k = k+1;
                }
                if (k > 0)
                    System.out.print(s+"^"+k+"*");
                else
                    s = s+1;
            }
        }
    }
