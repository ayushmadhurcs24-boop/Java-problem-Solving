import java.util.Scanner;

public class maxarr{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [][] arr= new int[a][a];
        int max = arr[0][0];
        for(int i =0;i<a;i++)
        {
            for(int j=0;j<a;j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i =0;i<a;i++)
        {
            for(int j=0;j<a;j++)
            {
                if(max<arr[i][j])
                {
                    max = arr[i][j];
                }
            }
        }
        System.out.println("maximum no:"+max);
    }
}