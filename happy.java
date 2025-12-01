import java.util.*;

public class happy {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int temp = a;
        while(temp!=1&&temp!=4){
            int sum =0;
            while(temp>0){
                int b = temp%10;
                sum+=b*b;
                temp/=10;
            }
            temp = sum;
        }
        if(temp==1){
            System.out.println("happy number");
        }
        else{
            System.out.println("not");
        }
    }
}