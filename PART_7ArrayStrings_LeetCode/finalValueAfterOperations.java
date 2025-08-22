package PART_7ArrayStrings_LeetCode;

public class finalValueAfterOperations {
    public static int soln(String[] operations){
        
        int ans=0;
        for(int i=0;i<operations.length;i++){
            String temp=operations[i];

            if(temp.equals("++x") || temp.equals("x++")){
                ans++;
            }
            else{
                ans--;
            }
        }
        System.out.println(ans);
        return ans;

    }
    public static void main(String[] args) {
        String s[]={"--x","x++","++x"};
        soln(s);

        
    }
    
}
