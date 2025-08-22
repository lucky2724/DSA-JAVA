package PART_58String_Builder;

public class stringFun {
    public static String fun(){
        StringBuilder name=new StringBuilder("VDK FAN BOY..");
        name.append(" Lucky");
        char ch=name.charAt(5);
        System.out.println(ch);
        return name.toString();
    }
    public static void main(String[] args) {
        
        System.out.println(fun());
    }
    
}
