package PART_34BinaryArray_LeetCode;

public class mostConsecutiveOnes {
   public static void main(String[] args) {
    int arr[]={1,2};
    int n=arr.length;
    int k=2;
    int temp=0;
    int ans=0;
    int l=0;

    for(int r=0;r<n;r++){
        if(arr[r]==0){
            temp++;
        }
        while(temp>k){
            if(arr[l]==0){
                temp--;
            }
            l++;

        }
        ans=Math.max(ans,r-l+1);
    }
    System.out.println(ans);

   }
    
}
