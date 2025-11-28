class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.prev=prev;
        this.data=data;
        this.next=null;
    }
}
class doublylinkedmethods{
    private Node head=null;
    private Node tail=null;
    public void insertlast(int data){
        Node newNode=new Node(data);
        if(tail==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode; 
    }
    public void insertfirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    public void forwardtraverse(){
    Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void backwardtraverse(){
       Node temp=tail;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.prev;
        }
        System.out.println("null"); 
    }
    public void deletelast(){
         if(tail==null){
            System.out.println("list is empty");
            return;
        }
         System.out.println("last deleted data:"+tail.data);
        tail=tail.prev;
        if(tail!=null){
            tail.next=null;
        }else{
            head=null;
        }

    }
    public void deletefirst(){
         if(head==null){
            System.out.println("list is empty");
            return;
        }
        System.out.println("first deleted data:"+head.data);
        head=head.next;
        if(head!=null){
            head.prev=null;
        }else{
            tail=null;
        }
    }
}
public class pro2{
public static void main(String[] args){
    doublylinkedmethods dlm=new doublylinkedmethods();
    
    dlm.insertfirst(10);
    dlm.insertfirst(20);
    dlm.insertfirst(30);
    dlm.insertfirst(40);
    dlm.insertlast(60);
    dlm.forwardtraverse();
    dlm.deletelast();
    dlm.forwardtraverse();
    dlm.deletefirst();
    dlm.forwardtraverse();
     dlm.backwardtraverse();
}
}
