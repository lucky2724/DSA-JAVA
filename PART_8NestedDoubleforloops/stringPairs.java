package PART_8NestedDoubleforloops;

public class stringPairs {
    static String rev(String s){
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            rev+=s.charAt(i);
        }
        return rev;
    }
    public static int soln6(String[] words){
        int ans=0;
        int n=words.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                String a=words[i];
                String b=words[j];

                String reverse=rev(b);

                if(reverse.equals(a)){

                    ans++;
                    break;
                }

            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String[] s={"ab","dc","ca","cd","ba"};
        System.out.println(soln6(s));
        
    }
    
}
