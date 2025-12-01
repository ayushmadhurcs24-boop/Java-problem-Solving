import java.util.*;

public class missing {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //int a = sc.nextInt();
        int b = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        for(int i =0;i<b;i++){
            set.add(sc.nextInt());
        }
        for(int i =1;i<=10;i++){
            if(!set.contains(i)){
                System.out.print(i+" ");
            }
        }
    }
}
