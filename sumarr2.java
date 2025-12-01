import java.util.*;

public class sumarr2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int sum =0;

        int[][] arr = new int[a][a];
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < a; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for(int [] row : arr){
            for(int elements:row){
                sum+=elements;
            }
        }
        System.out.println(sum);
    }}