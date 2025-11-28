class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class circularsinglemethods{

    private Node head=null;
    public void insertend(int data){
        Node newNode=new Node(data);
        if(head==null){
           head=newNode;
           newNode.next=head;
           return;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.next=head;
}
public void insertfirst(int data){
        Node newNode=new Node(data);
        if(head==null){
           head=newNode;
           newNode.next=head;
           return;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.next=head;
        head=newNode;
}
public void deletefirst(){
        if(head==null){
            System.out.println("list empty");
           return;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        if(head.next==head){
            head=null;
            return;
        }
        head=head.next;
        temp.next=head;

}
public void deletelast(){
        if(head==null){
            System.out.println("list empty");
           return;
        }
        if(head.next==head){
            head=null;
            return;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=head;

}
public void insertposition(int data,int index){
        Node newNode=new Node(data);
        if(index==1){
            insertfirst(data);
           return;
        }
        Node temp=head;
        for(int i=1;i<index-1;i++){
            temp=temp.next;
            if(temp==head){
                return;
            }
        newNode.next=temp.next;
       temp.next=newNode;
        }
    }
    public void deleteposition(int index){
        if(head==null){
            System.out.println("no data");
            return;
        }
          if(head.next==head){
            head=null;
           return;
        }
        Node temp=head;
        int count=0;
        while(count<position-1&&temp.next!=head){
            temp=temp.next;
            count++;
            if(temp.next==head){
                System.out.println("positions out of bounds");
                return;
            }
        }
        temp.next=temp.next.next;
    }
        public void display(){
            if(head==null){
                System.out.println("no data");
                return;
            }
            Node temp=head;
            do{
                System.out.print(temp.data+"->");
                temp=temp.next;
            }while(temp!=head);{
            System.out.println();
    }
}
}
public class pro3{
    public static void main(String[] args){
        circularsinglemethods csm=new circularsinglemethods();
        csm.insertend(10);
        csm.insertend(20);
        csm.insertend(30);
        csm.display();
        csm.insertfirst(40);
         csm.display();
         csm.insertposition(50,3);
         csm.display();
         csm.deletefirst();
         csm.display();
         csm.deletelast();
         csm.display();
         csm.deleteposition(2);
         csm.display();
    }
}