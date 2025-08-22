package PART_20_2dArrays;

public class syntax {
    public static void main(String[] args) {
        int[][]arr={{1,2,3},{2,3,5},{3,5,7}};
        arr[0][0]=10;  //change value
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
               // System.out.println(arr[i][j]);
            }
        }

        for(int i=0;i<arr.length;i++){
            //System.out.println(arr[0][i]+" ");  //print rows
            
            System.out.println(arr[i][0]+" ");   //print cols
        }
        
    }
    
}
