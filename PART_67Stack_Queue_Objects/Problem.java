package PART_67Stack_Queue_Objects;
import java.util.*;
class cricket{
    String name;
    int runs;
    String nickname;

    cricket(String name,int runs,String nickname){
        this.name=name;
        this.runs=runs;
        this.nickname=nickname;
    }
}
public class Problem {
    public static void main(String[] args) {
        String name[]={"Vignesh","Dinesh","Arjun","Pavan"};
        int runs[]={0,100,45,18};
        String nickname[]={"Vig","dinu","Bhai","paav"};

        

        Stack<cricket>st=new Stack<>();

        for(int i=0;i<name.length;i++){
            
            st.push(new cricket(name[i], runs[i], nickname[i]));
        }

       //cricket top=st.pop();
       //cricket top2=st.peek();
      // System.out.println(top.name+" "+top.runs+" "+" "+top.nickname);
       //System.out.println(top2.name+" "+top2.runs+" "+" "+top2.nickname);

       //ITERATE//

       for(cricket temp:st){
        System.out.println(temp.name+" "+temp.runs+" "+" "+temp.nickname);
       }



    }
    
}
