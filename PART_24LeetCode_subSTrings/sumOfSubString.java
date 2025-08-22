package PART_24LeetCode_subSTrings;

public class sumOfSubString {
    public static void main(String[] args) {
        String s="animuthyam";
        int sl=3;
        int ans=0;

        for(int i=0;i<s.length()-(sl+1);i++){
            int j=i+sl-1;
            int temp=0;
            for(int k=i;k<=j;k++){
                int val=s.charAt(k);
                temp+=val;
            }
            ans=Math.max(ans,temp);
        }
        System.out.println(ans);     

    }

}
