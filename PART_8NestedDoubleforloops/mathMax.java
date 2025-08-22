package PART_8NestedDoubleforloops;

public class mathMax {
    public static void main(String[] args) {
        int arr[]={12,2,3,34,321,3};
        int ans=0;

        for (int i=0;i<arr.length;i++){
            ans=Math.max(arr[i],ans);
        }
        System.out.println(ans);
    }
    
    
}
