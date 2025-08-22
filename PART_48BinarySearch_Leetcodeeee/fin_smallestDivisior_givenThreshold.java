package PART_48BinarySearch_Leetcodeeee;

public class fin_smallestDivisior_givenThreshold {
    public static boolean isPossible(int arr[],int threshold,int k){
        
        for(int i=0;i<arr.length;i++){
            int upper=arr[i]/k;
            if((arr[i]%k) != 0){
                upper++;
            }
            threshold-=upper;
            if(threshold<0){
                return false;
            }
        }
        return true;
       
    }
    public static void main(String[] args) {
        int arr[]={44,33,22,11,1};
        int threshold=5;

        int l=1;
        int r=Integer.MAX_VALUE;

        while(l<=r){
            int mid=l+(r-l)/2;
            boolean temp=isPossible(arr, threshold, mid);
            if(temp==true){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }   
        System.out.println(l);
  
    }
}
