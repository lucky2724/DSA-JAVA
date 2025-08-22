package PART_21_2D_Leetcode;

public class diagonalsTRueOrfalse {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,11},{4,1,6,12},{7,8,1,13}};
        int r=arr.length;
        int c=arr[0].length;

        int i=0;
        int j=0;
        boolean valid=true;
        int temp=arr[i][j];

        while(i<r && j<c){
            //System.out.println(arr[i][j]);
            if(arr[i][j]!=temp){
                valid=false;
            }
            
            i++;
            j++;
        }
        System.out.println(valid);

    }
    
}
