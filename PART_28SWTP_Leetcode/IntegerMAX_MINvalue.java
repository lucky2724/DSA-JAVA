package PART_28SWTP_Leetcode;

public class IntegerMAX_MINvalue {
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);

        int arr[]={3,1,3,33,211,-3,-56,-987};

        int tmin=Integer.MAX_VALUE;
        int tmax=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            tmax=Math.max(tmax,arr[i]);
            
            tmin=Math.min(tmin,arr[i]);
           
        }

        System.out.println("MAx: "+tmax);
        System.out.println("Min: "+tmin);
    }
    
}
