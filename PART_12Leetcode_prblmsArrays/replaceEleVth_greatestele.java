package PART_12Leetcode_prblmsArrays;

public class replaceEleVth_greatestele {
    public static int[] replace(int[] ele){
        int n=ele.length;
        for(int i=0;i<n;i++){
            int rightMax=-1;
            for(int j=i+1;j<n;j++){
                rightMax=Math.max(rightMax,ele[j]);
               rightMax=ele[i];
            }
        }
        return ele;

    }
    public static void main(String[] args) {
        int s[]={17,18,5,4,6,1};
        replace(s);

    }
    
}
