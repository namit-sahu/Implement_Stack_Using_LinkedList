class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
class MyStack{
    Node head;
    int size;
    void push(int ele){
        Node temp = new Node(ele);
        if(size==0) head=temp;
        else{
            temp.next=head;
            head=temp;
        }
        size++;
    }
    int pop(){
        if(size==0){
            System.out.println("Stack is Empty!");
        }
        int x=head.val;
        head=head.next;
        size--;
        return x;
    }
    int peek(){
        if(size==0){
            System.out.println("The Stack is Empty!");
        }
        return head.val;
    }
    int size(){
        if(size==0){
            System.out.println("Stack is empty!");
        }
        return size;
    }
    void display(){
        if(size==0) System.out.println("Stack is Empty!");
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
        System.out.println();
    }
}
public class Stack_LL {
    public static void main(String[] args) {
        MyStack st=new MyStack();
        st.push(10); st.push(20); st.push(30); st.push(40); st.push(50);
        st.display();
        st.pop();
        st.display();
        System.out.println(st.peek());
        System.out.println(st.size());
    }
}
