public class Main {
    static class Node {
        int id,priority; String name,dueDate; Node next;
        Node(int i,String n,int p,String d){id=i;name=n;priority=p;dueDate=d;}
    }
    static Node head,current;
    static void addBeginning(int id,String n,int p,String d){
        Node x=new Node(id,n,p,d);
        if(head==null){head=x;x.next=x;}
        else{Node last=head;while(last.next!=head)last=last.next;
            x.next=head;last.next=x;head=x;}
        if(current==null)current=x;
    }
    static void addEnd(int id,String n,int p,String d){
        if(head==null){addBeginning(id,n,p,d);return;}
        Node x=new Node(id,n,p,d),last=head;
        while(last.next!=head)last=last.next;
        last.next=x;x.next=head;
    }
    static void addAtPosition(int id,String n,int p,String d,int pos){
        if(pos<=1){addBeginning(id,n,p,d);return;}
        if(head==null){System.out.println("Invalid position");return;}
        Node t=head;
        for(int i=1;i<pos-1 && t.next!=head;i++)t=t.next;
        Node x=new Node(id,n,p,d);x.next=t.next;t.next=x;
    }
    static void remove(int id){
        if(head==null)return;
        Node p=head,prev=null;
        do{
            if(p.id==id){
                if(p==head && p.next==head){head=current=null;return;}
                if(prev==null){Node last=head;while(last.next!=head)last=last.next;
                    head=head.next;last.next=head;}
                else prev.next=p.next;
                if(current==p)current=p.next;
                return;
            }
            prev=p;p=p.next;
        }while(p!=head);
        System.out.println("Task not found");
    }
    static void viewCurrentAndNext(){
        if(current==null){System.out.println("No tasks");return;}
        System.out.println("Current: "+current.id+" "+current.name);
        current=current.next;
        System.out.println("Next task: "+current.id+" "+current.name);
    }
    static void display(){
        if(head==null){System.out.println("No tasks");return;}
        Node p=head;
        do{System.out.println(p.id+" | "+p.name+" | Priority: "+p.priority+" | Due: "+p.dueDate);p=p.next;}
        while(p!=head);
    }
    static void searchPriority(int priority){
        if(head==null)return;
        Node p=head;boolean found=false;
        do{if(p.priority==priority){System.out.println(p.name+" (ID "+p.id+")");found=true;}p=p.next;}
        while(p!=head);
        if(!found)System.out.println("No task with this priority");
    }
    public static void main(String[] args){
        addEnd(1,"Assignment",2,"20-11-2026");
        addEnd(2,"Prepare notes",1,"21-11-2026");
        addBeginning(3,"Revise Java",3,"19-11-2026");
        System.out.println("Tasks:");display();
        viewCurrentAndNext();
        System.out.println("\\nPriority 1:");searchPriority(1);
        remove(2);System.out.println("\\nAfter removing task 2:");display();
    }
}
