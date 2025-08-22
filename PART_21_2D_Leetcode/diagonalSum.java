package PART_21_2D_Leetcode;

public class diagonalSum {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,11},{4,5,6,12},{7,8,9,13}};
        int r=arr.length;
        int c=arr[0].length;

        int i=0;
        int j=0;
        int sum=0;

        while(i<r && i<c){
            sum+=arr[i][j];
            i++;
            j++;
        }
        System.out.println("sum:"+sum);
        
    }
    
}
