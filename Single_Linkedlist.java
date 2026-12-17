class Node{
    int data;
    Node next;
    Node(int val){
        this.data=val;
        this.next=null;
    }
}
class train{
    Node head=null;
    void addNode(int val){
        Node s1=new Node(val);
        if(head==null){
            head=s1;
        }
        else{
            Node tc=head;
            while(tc.next!=null){
                tc=tc.next;
            }
            tc.next=s1;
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
        Node s1=new Node(val);
        if(head==null){
            head=s1;
        }
        else{
            s1.next=head;
            head=s1;
        }
    }
    void deleteend(int val){
        if(head==null){
            System.out.println("no nodes");
        }
            else if(head.next==null){
                head=null; 
            }
            else{
                 Node tc=head;
                while(tc.next.next!=null){
                    tc=tc.next;
                }
                tc.next=null;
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
            Node tc=head.next;
            head.next=null;
            head=tc;
        }
    }
}
class Main{
    public static void main(String[] args){
        train asraexp=new train();
        asraexp.addNode(20);
        asraexp.addNode(30);
        asraexp.addNode(40);
        asraexp.addNode(50);
        asraexp.printdata();
        asraexp.addbegin(60);
        asraexp.printdata();
        asraexp.deleteend(50);
        asraexp.printdata();
        asraexp.deletebegin(60);
        asraexp.printdata();
    }
}
