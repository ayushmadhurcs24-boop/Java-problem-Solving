import java.util.Scanner;

public class sum{
    public static void main (String[] args )
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int temp = a;
        int sum =0;
        while(temp<0|| temp>0 )
        {
            int d = temp%10;
            sum+=d;
            temp/=10;
        }
        if(a<0)
        {
            System.out.println(-(sum));
        }
        else {
            System.out.println(sum);
        }

    }
}