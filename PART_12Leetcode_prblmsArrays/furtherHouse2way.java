package PART_12Leetcode_prblmsArrays;

public class furtherHouse2way {
    public static int maxDif(int[] colors){
    int n=colors.length;
    int max=0;
    

    for(int i=0;i<n-1;i++){
        if(colors[i]!=colors[n-1]){
            max=Math.max(max,n-1-i);
            break;
        }
    }
    for(int i=n-1;i>=1;i--){
        if(colors[0]!=colors[i]){
            max=Math.max(max,i);
            break;
        }
    }
    return max;


}
    public static void main(String[] args) {
           int s[]={1,1,1,6,1,1,1};
        System.out.println(maxDif(s));
        
    }
    
}
