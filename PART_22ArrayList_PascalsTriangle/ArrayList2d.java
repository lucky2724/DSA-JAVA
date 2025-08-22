package PART_22ArrayList_PascalsTriangle;

import java.util.ArrayList;

public class ArrayList2d {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>>arr=new ArrayList<>();

        ArrayList<Integer>temp=new ArrayList<>();
        temp.add(1);
        temp.add(2);
        temp.add(3);

        ArrayList<Integer>temp2=new ArrayList<>();
        temp2.add(4);
        temp2.add(5);
        temp2.add(6);

        ArrayList<Integer>temp3=new ArrayList<>();
        temp3.add(7);
        temp3.add(8);
        temp3.add(9);

        arr.add(temp);
        arr.add(temp2);
        arr.add(temp3);

        System.out.println(arr);


    }

    
}
