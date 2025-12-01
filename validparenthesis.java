import java.util.*;
import java.util.Stack;

public class validparenthesis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Stack<Character> st = new Stack<>();
        boolean isvalid = true;
        for (char ch : s.toCharArray()) {
            if (ch == '[' || ch == '{' || ch == '(') {
                st.push(ch);
            } else {
                if (st.isEmpty()) {
                    isvalid = false;
                    break;
                }
                char top = st.pop();
                if((ch ==')'&& top!='(')||(ch =='}'&&top!='{')||(ch ==']'&&top!='[')){
                    isvalid= false;
                    break;
                }
            }
        }
        if(!st.isEmpty()){
            isvalid = false;
        }
        System.out.println(isvalid);

    }
}