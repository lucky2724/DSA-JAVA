package PART_19HashSet;

import java.util.HashSet;

public class HashSET {
    public static void main(String[] args) {
        HashSet<Integer>hs=new HashSet<>();
        hs.add(4);
        hs.add(6);
        hs.add(7);
        hs.add(66);
        hs.add(4);//duplicates not allowed   //[4,6,7]
        hs.remove(4);  //remove
        System.out.println(hs);
        System.out.println(hs.size());  ///siize

        if(hs.contains(66)){
            System.out.println("Undhi macha...");
        }else{
            System.out.println("Ledhu macha...");
        }
    }
    
}
