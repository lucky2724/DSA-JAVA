package PART_51Binary_SearChLeetcode;

public class capacityOfPackages {
    public static boolean isPossible(int arr[],int days,int k){
        int load=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>k){
                return false;
            }

            if(arr[i]+load>k){
                days--;
                load=0;
            }
            load+=arr[i];

            if(days==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        int days=5;

        int l=1;
        int r=Integer.MAX_VALUE;

        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(arr, days, mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        System.out.println(l);
    }
    
}
