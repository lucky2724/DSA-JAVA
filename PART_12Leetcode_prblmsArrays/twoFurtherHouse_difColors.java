package PART_12Leetcode_prblmsArrays;

public class twoFurtherHouse_difColors {
    public static int maxDistance(int[] colors){
        int n=colors.length;
        int max=0;

        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(colors[i]!=colors[j]){
                    int dif=j-i;
                    max=Math.max(max,dif);
                }
            }
            
        }
        return max;
    }
    public static void main(String[] args) {
        int s[]={1,1,1,6,1,1,1};
        System.out.println(maxDistance(s));
        
    }
    
}
