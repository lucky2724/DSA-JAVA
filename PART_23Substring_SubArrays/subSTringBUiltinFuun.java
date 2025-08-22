package PART_23Substring_SubArrays;

import java.util.ArrayList;

public class subSTringBUiltinFuun {
      public static void main(String[] args) {

        String s="luck";
        ArrayList<String>arr=new ArrayList<>();

        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
               String temp=s.substring(i, j+1);
               arr.add(temp);
               
            }
        }
        System.out.println(arr);
    }
    
}
