package PART_31VaribleSize_SlidingWindow;

public class variableSizeBUS {
    public static void main(String[] args) {
        int[] arr={1,5,3,1,9};
        int n=arr.length;
        int l=0;
        int temp=0;
        int ans=Integer.MIN_VALUE;
        int maxWt=10;

        for(int r=0;r<n;r++){
            temp+=arr[r];

            while(temp>maxWt){
                temp-=arr[l];
                l++;
            }

            ans=Math.max(ans,r-l+1);
        }
        System.out.println(ans);
    }
    
}
