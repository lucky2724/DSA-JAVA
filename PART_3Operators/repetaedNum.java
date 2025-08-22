package PART_3Operators;

public class repetaedNum {
    public static void main(String[] args) {
        int arr[]={1,2,2,3,5,6,4,2,3,4,5,6,7,8,9,6,4,3,2,45,1,2,1};

        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==3){
                count+=1;
            }
        }
        System.out.println(count);
    }
    
}
