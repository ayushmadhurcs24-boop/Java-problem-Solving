import java.util.*;

public class revers{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String  a = sc.nextLine();
        String b = a.trim();
        String []c = b.split("\\s+");
        for(int i =0;i<c.length;i++) {
            System.out.println(c[i]);
        }
        StringBuilder sb = new StringBuilder();
        for(int i =c.length-1;i>=0;i--){
            sb.append(c[i]);
            if(i!=0){
                sb.append(" ");
            }
        }
        System.out.println(sb.toString());
    }
}