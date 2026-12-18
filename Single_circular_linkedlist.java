class Node{
    int data;
    Node next;
    Node(int val){
        this.data=val;
        this.next=null;
    }
}
class SCLL{
    Node head=null;
    void addend(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.next=head;
        }
        else{
            Node tc=head;
            while(tc.next!=head){
                tc=tc.next;
            }
            tc.next=n1;
            n1.next=head;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("no nodes");
        }
        else{
            Node tc=head;
            while(tc.next!=head){
                System.out.print(tc.data+"-> ");
                tc=tc.next;
            }
            System.out.println(tc.data+"-> connected to head");
        }
    }
    void addbegin(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.next=head;
        }
        else{
            Node tc=head;
            while(tc.next!=head){
                tc=tc.next;
            }
            tc.next=n1;
            n1.next=head;
            head=n1;
        }
    }
    void deleteend(int val){
        Node tc=head;
        while(tc.next.next!=head){
            tc=tc.next;
        }
        tc.next.next=null;
        tc.next=null;
        tc.next=head;
    }
    void deletebegin(int val){
        Node tc=head;
        if(head==null){
            System.out.println("no nodes");
            
        }
        else if(head.next==null)
        {
            head=null;
        }
        while(tc.next!=head){
            tc=tc.next;
        }
        tc.next=head.next;
        head=head.next;
    }
}
class Main{
    public static void main(String[] args){
        SCLL s=new SCLL();
        s.addend(10);
        s.addend(20);
        s.addbegin(30);
        s.printdata();
        s.addend(40);
        s.printdata();
        s.addbegin(50);
        s.deleteend(40);
        s.deletebegin(50);
        s.printdata();
  }
}
