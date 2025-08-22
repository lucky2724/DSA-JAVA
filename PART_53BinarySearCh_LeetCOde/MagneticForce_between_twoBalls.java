package PART_53BinarySearCh_LeetCOde;

import java.util.Arrays;

public class MagneticForce_between_twoBalls {
    public static boolean isPossible(int arr[],int m,int k){
        int prev=arr[0];
        m-=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]-prev>=k){
                m-=1;
                prev=arr[i];
            }

            if(m<=0){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,7};
        int m=3;
        int l=0;
        int r=Integer.MAX_VALUE;
        Arrays.sort(arr);

        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(arr, m, mid)){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        System.out.println(r);
        System.out.println(">>>>><<<<<>>>>>><<<<<===>Hiiiiiiiiii<===>>>>><<<<<>>>>><<<<<");
    }
    
}



