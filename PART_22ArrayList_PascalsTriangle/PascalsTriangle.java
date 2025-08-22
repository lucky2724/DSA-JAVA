package PART_22ArrayList_PascalsTriangle;

import java.util.ArrayList;

public class PascalsTriangle {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>>ans=new ArrayList<>();
        int num=5;

        ArrayList<Integer>firstRow=new ArrayList<>();
        firstRow.add(1);
        ans.add(firstRow);

        for(int i=1;i<num;i++){
            ArrayList<Integer>tempRow=new ArrayList<>();
            tempRow.add(1);
            
            for(int j=1;j<i;j++){
                int val=ans.get(i-1).get(j)+ans.get(i-1).get(j-1);
                tempRow.add(val);
            }

            tempRow.add(1);
            ans.add(tempRow);
        }

        System.out.println(ans);
    }
    
}
