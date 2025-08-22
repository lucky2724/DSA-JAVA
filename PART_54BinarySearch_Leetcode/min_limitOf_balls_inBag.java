package PART_54BinarySearch_Leetcode;

public class min_limitOf_balls_inBag {
    public static boolean isPossible(int arr[],int maxOperations,int k){
        for(int i=0;i<arr.length;i++){
            int temp=arr[i]/k;

            if(arr[i]%k!=0){
                temp++;
            }

            temp--;

            maxOperations-=temp;

            if(maxOperations<0){
                return false;
            }
           
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={2,4,8,2};
        int maxOperations=4;
        int l=1;
        int r=Integer.MAX_VALUE;

        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(arr, maxOperations, mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        System.out.println(l);
    }
    
}
