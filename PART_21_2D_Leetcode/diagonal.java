package PART_21_2D_Leetcode;

public class diagonal {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,11},{4,5,6,12},{7,8,9,13}};
        int r=arr.length;
        int c=arr[0].length;

        for(int i=0;i<r;i++){
          System.out.print(arr[i][c-i-1]+" ");
                
        }
        
    }
    
}
