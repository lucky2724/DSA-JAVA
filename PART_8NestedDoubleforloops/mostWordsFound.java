package PART_8NestedDoubleforloops;

public class mostWordsFound {
    public static int soln5(String[] sentences){
        int ans=0;

        for(int i=0;i<sentences.length;i++){

            String s=sentences[i];
            int temp=1;

            for(int j=0;j<s.length();j++){
                if(s.charAt(j)==(' ')){
                    temp++;
                }
            }
            ans=Math.max(ans,temp);
          
        }

        
        return ans;
    }
    public static void main(String[] args) {
        String s[]={"my name is lucky","pandu is  everyboy"};
        System.out.println(soln5(s));
        
    }
    
}
