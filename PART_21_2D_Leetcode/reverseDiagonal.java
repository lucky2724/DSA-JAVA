package PART_21_2D_Leetcode;

public class reverseDiagonal {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,11},{4,5,6,12},{7,8,9,13}};
        int r=arr.length;
        int c=arr[0].length;

        int i=0;
        int j=c-1;

        while(i<r && i>=0){
            System.out.print(arr[i][j]+ " ");
            i++;
            j--;
        }
    }
    
}
