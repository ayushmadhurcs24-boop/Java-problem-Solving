import java.util.*;

class animal{
    int id;
    public void setId(int a){
        id = a;
    }
    public int getId(){
        return id;
    }
}
class dog extends animal{
    public String language(){
        return "BARK";
    }
}
class inheritance{
    public static void main(String[] args)
    {
        dog b = new dog();
        b.setId(4);
        System.out.println(b.getId());
        System.out.println(b.language());
    }
}