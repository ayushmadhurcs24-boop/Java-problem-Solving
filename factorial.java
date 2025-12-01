import java.util.Scanner;

public class factorial{
    public static int fact(int num)
    {
       int f=1;
        for(int i =1;i<=num;i++)
        {
            f*=i;
        }
        return f;
    }
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(fact(a));
    }
}