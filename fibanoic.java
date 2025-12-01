import java.util.*;

public class fibanoic {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int first =0;
        int second = 1;
        int count = 2;
        if(a==0) {
            System.out.println("0");
        }
        else if(a==1) {
            System.out.println("1");
        }
        else{
            int fib =0;
        while(count<=a){
             fib = first +second;
            first = second;
            second = fib;
            count++;
        }
        System.out.println(fib);}
    }
}
