import com.sun.jdi.CharValue;

import java.util.Scanner;

public class stri{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String b = sc.nextLine();
        System.out.println("NAME:"+name);
        System.out.println("LENGTH:"+name.length());
        System.out.println(name.equals(b));
        System.out.println("UPPERCASE:"+name+b.toUpperCase());
        System.out.println(name.charAt(0));
        System.out.println("LASTCHAR:"+ name.charAt(name.length()-1));
        System.out.println(name.concat(b));
        System.out.println(name.contains("am"));
    }
}