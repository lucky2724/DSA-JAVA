package PART_58String_Builder;

public class stringBuilder {
    public static void main(String[] args) {
        StringBuilder name=new StringBuilder("lucky ");

        name.append("Surya");
        name.append(7);
        System.out.println(name);

        name.reverse();
        System.out.println(name.isEmpty());

        System.out.println(name.length());
        System.out.println(name);

        String s=name.toString();
        System.out.println(s);

        
    }
    
}
