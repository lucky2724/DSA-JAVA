package PART_35VS_SW_Leetcode;

public class MaxmizeThe_confusionOfExam {
    public static void main(String[] args) {
        String s="TFTTFTT";
        int k=1;
        int cnt1=0;
        int cnt2=0;
        int n=s.length();
        int ans=0;
        int l=0;

        for(int r=0;r<n;r++){
            char ch=s.charAt(r);
            if(ch=='T'){
                cnt1++;
            }else{
                cnt2++;
            }

            while(Math.min(cnt1,cnt2)>k){
                char ch2=s.charAt(l);
                if(ch2=='T'){
                    cnt1--;
                }else{
                    cnt2--;
                }
                l++;
            }
            ans=Math.max(ans,r-l+1);
        }
        System.out.println(ans);
    }
    

}
