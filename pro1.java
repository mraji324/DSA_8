class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class QueueMethods{
    private Node front=null;
    private Node rear=null;
    public void enQueue(int data){
        Node newNode=new Node(data);
        if(rear==null){
            rear=front=newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;
    }
    public void deQueue(){
        if(front==null){
            System.out.println("queue is empty");
            return;
        }
        front=front.next;
        if(front==null){
            rear=null;
        }
    }
    public void display(){
        Node temp=front;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void front(int data){
        if(front==null){
            System.out.print("empty queue");
            return;
        }
        else{
            System.out.println("element is:"+front.data);
        }
    }
}
public class pro1{
    public static void main(String[] args){
        QueueMethods qm=new QueueMethods();
        qm.enQueue(20);
        qm.enQueue(30);
        qm.enQueue(10);
        qm.enQueue(40);
        qm.display();
        qm.deQueue();
        qm.display();
        qm.front(30);
        qm.display();
    }

}
