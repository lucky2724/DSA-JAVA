package PART_65Stack_Queue_LeetCode;
import java.util.*;
class MyStack {

    Queue<Integer>q;
    public MyStack() {
        q=new LinkedList<>();
        
    }
    
    public void push(int x) {
        q.add(x);
        int temp=1;
        while(temp<q.size()){
            int ans=q.poll();
            q.add(ans);
            temp++;
        }

    }
    
    public int pop() {
        return q.poll();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return q.isEmpty();

    }
}

public class implement_stackUsing_queues {
    public static void main(String[] args) {

        MyStack my=new MyStack();
        System.out.println(my.empty());
        
    }
    
}
