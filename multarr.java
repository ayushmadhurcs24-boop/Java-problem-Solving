import java.util.Scanner;

public class multarr{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int [][] arr = new int[a][a];
        int [][] arr1 = new int[a][a];
        int [][] result = new int [a][a];
        for(int i =0;i<a;i++)
        {for(int j =0 ;j<a;j++)
        {
            arr[i][j] =  sc.nextInt();
        }
    }
        for(int i =0;i<a;i++)
        {
            for(int j =0;j<a;j++)
            {
                arr1[i][j]= sc.nextInt();
            }
        }
        for(int i =0;i<a;i++)
        {
            for(int j = 0;j<a;j++)
            {
                result[i][j]= 0;
                for(int k =0;k<a;k++){
                result[i][j]+= arr[i][k]*arr1[k][j];
            }
            }
        }
        for(int i =0;i<a;i++)
        {
            for(int j=0;j<a;j++)
            {
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }
}