package PART_68DeQueue;

import java.util.*;

    class students{
        String name;
        int age;
        String flag;

        students(String name,int age,String flag){
            this.name=name;
            this.age=age;
            this.flag=flag;

        }
    }
    public class Deque_Inobjects {
    public static void main(String[] args) {
        String name[]={"Vignesh","Dinesh","Arjun","Pavan"};
        int age[]={18,20,25,89};
        String flag[]={"red","yellow","blue","green"};

        Deque<students>dq=new LinkedList<>();

        for(int i=0;i<name.length;i++){
            dq.addLast(new students(name[i], age[i], flag[i]));
        }

        while(!dq.isEmpty()){
         students first=dq.pollFirst();
         System.out.println(first.name+" "+first.age+" "+first.flag);

         if(!dq.isEmpty()){
            students last=dq.pollLast();
            System.out.println(last.name+" "+last.age+" "+last.flag);

         }

        }

       
    }
    
}
