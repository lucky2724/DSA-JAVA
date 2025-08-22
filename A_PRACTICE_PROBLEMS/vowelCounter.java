package A_PRACTICE_PROBLEMS;

public class vowelCounter {
    public static void main(String[] args) {
        String s="Aapple";
        s=s.toLowerCase();

       int count=0;
        for(int i=0;i<s.length();i++){
            char  ch=s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' ||  ch=='u'){
                count+=1;
            }
        }
        System.out.println(count);
    }
    
}
