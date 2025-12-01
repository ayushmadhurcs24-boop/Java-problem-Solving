import java.util.Scanner;

public class functions{
    public static void sendmessages(){
        System.out.println("Welcome to java,bhai");
    }
    public static int square(int num){
        return num*num;
    }
    public static void checkevenorodd(int num){
        if(num%2==0)
        {
            System.out.println("EVEN");
        }
        else{
            System.out.println("ODD");
        }
    }

    public static void main(String[] args){
        sendmessages();
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(square(number));
        checkevenorodd(number);
    }
}