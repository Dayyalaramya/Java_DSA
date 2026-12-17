class Node{
    int data;
    Node next;
    Node prev;
    Node(int val){
        this.data=val;
        this.next=null;
        this.prev=null;
    }
}
class train{
    Node head=null;
    void addend(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
        }
        else{
            Node tc=head;
            while(tc.next!=null){
                tc=tc.next;
            }
            tc.next=n1;
            n1.prev=tc;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("data is not present");
        }
        else{
            Node tc=head;
            while(tc!=null){
                System.out.print(tc.data+">");
                tc=tc.next;
            }
            System.out.println("end list");
        }
    }
    void addbegin(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
        }
        else{
            n1.next=head;
            head.prev=n1;
            head=n1;
        }
    }
    void deleteend(){
        if(head==null){
            System.out.println("no nodes");
        }
            else if(head.next==null){
                head=null; 
            }
            else{
                 Node tc=head;
                while(tc.next!=null){
                    tc=tc.next;
                }
                tc.next=null;
                tc.prev.next=null;
            }
        
    }
    void deletebegin(int val){
        if(head==null){
            System.out.println("no nodes");
        }
        else if(head.next==null){
            head=null;
        }
        else{
            head=head.next;
            head.prev.next=null;
            head.prev=null;
            
        }
    }
}
class Main{
    public static void main(String[] args){
        train asraexp=new train();
        asraexp.addend(20);
        asraexp.addend(30);
        asraexp.addend(40);
        asraexp.addend(50);
        asraexp.printdata();
        asraexp.addbegin(60);
        asraexp.printdata();
        asraexp.deleteend();
        asraexp.printdata();
        asraexp.deletebegin(60);
        asraexp.printdata();
    }
}
