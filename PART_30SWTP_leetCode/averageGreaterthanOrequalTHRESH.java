package PART_30SWTP_leetCode;

public class averageGreaterthanOrequalTHRESH {
    public static void main(String[] args) {
        int arr[]={2,2,2,2,5,5,5,8};
        int n=arr.length;
        int k=3;
        int threshold=4;
        int l=0;
        int temp=0;
        int ans=0;

        for(int r=0;r<n;r++){
            temp+=arr[r];

            if(r-l==k){
                temp-=arr[l];
                l++;
            }
            if(r-l+1==k){
                if(temp/k>=threshold){
                    ans+=1;
                }
            }
        }
        System.out.println(ans);
    }
    
}
