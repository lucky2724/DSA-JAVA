package PART_7ArrayStrings_LeetCode;

public class jewels_stones {
    public static int soln4(String jewels,String stones){
        int ans=0;
        for(int i=0;i<jewels.length();i++){
            for(int j=0;j<stones.length();j++){
                char ch1=jewels.charAt(i);
                char ch2=stones.charAt(j);

                if(ch1==ch2){
                    ans++;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String s="aA";
        String b="aAAbbb";
        System.out.println(soln4(s, b));
    
}
    
}
