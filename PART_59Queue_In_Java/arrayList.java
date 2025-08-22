package PART_59Queue_In_Java;

import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<String>arr=new ArrayList<>();
        arr.add("lucky");
        arr.add("surya");
        arr.remove(0);   //o(n) time complexity
        System.out.println(arr);
    }
    
}
