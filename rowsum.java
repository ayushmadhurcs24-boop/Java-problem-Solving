import java.util.Scanner;

public class rowsum{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        int [][] arr = new int[a][a];
        for(int i =0;i<a;i++)
        {
            for(int j =0;j<a;j++)
            {
                arr[i][j]= sc.nextInt();
            }
        }
        for(int i =0;i<a;i++) {
            int sum =0;
            for (int j = 0; j < a; j++) {
                sum += arr[i][j];
            }

            System.out.println("ROW" + (i + 1 )+":"+sum);
        }
    }
}