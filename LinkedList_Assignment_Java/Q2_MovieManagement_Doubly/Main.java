public class Main {
    static class Node {
        String title,director; int year; double rating;
        Node prev,next;
        Node(String t,String d,int y,double r){title=t;director=d;year=y;rating=r;}
    }
    static Node head,tail;

    static void addBeginning(String t,String d,int y,double r){
        Node x=new Node(t,d,y,r);
        if(head==null)head=tail=x;
        else{x.next=head;head.prev=x;head=x;}
    }
    static void addEnd(String t,String d,int y,double r){
        Node x=new Node(t,d,y,r);
        if(tail==null)head=tail=x;
        else{tail.next=x;x.prev=tail;tail=x;}
    }
    static void addAtPosition(String t,String d,int y,double r,int pos){
        if(pos<=1){addBeginning(t,d,y,r);return;}
        Node p=head;
        for(int i=1;p!=null && i<pos-1;i++)p=p.next;
        if(p==null){System.out.println("Invalid position");return;}
        if(p==tail){addEnd(t,d,y,r);return;}
        Node x=new Node(t,d,y,r); x.next=p.next; x.prev=p;
        p.next.prev=x; p.next=x;
    }
    static void remove(String title){
        Node p=head;
        while(p!=null && !p.title.equalsIgnoreCase(title))p=p.next;
        if(p==null){System.out.println("Movie not found");return;}
        if(p==head)head=p.next; else p.prev.next=p.next;
        if(p==tail)tail=p.prev; else p.next.prev=p.prev;
    }
    static void searchDirectorOrRating(String director,double rating){
        Node p=head; boolean found=false;
        while(p!=null){
            if(p.director.equalsIgnoreCase(director)||p.rating==rating){
                print(p); found=true;
            } p=p.next;
        }
        if(!found)System.out.println("No matching movie");
    }
    static void updateRating(String title,double rating){
        Node p=head;
        while(p!=null && !p.title.equalsIgnoreCase(title))p=p.next;
        if(p==null)System.out.println("Movie not found");else p.rating=rating;
    }
    static void print(Node p){System.out.println(p.title+" | "+p.director+" | "+p.year+" | "+p.rating);}
    static void forward(){for(Node p=head;p!=null;p=p.next)print(p);}
    static void reverse(){for(Node p=tail;p!=null;p=p.prev)print(p);}
    public static void main(String[] args){
        addEnd("3 Idiots","Rajkumar Hirani",2009,8.4);
        addBeginning("Dangal","Nitesh Tiwari",2016,8.3);
        addAtPosition("PK","Rajkumar Hirani",2014,8.1,2);
        System.out.println("Forward:");forward();
        System.out.println("\\nReverse:");reverse();
        System.out.println("\\nSearch by director or rating 8.3:");
        searchDirectorOrRating("Rajkumar Hirani",8.3);
        updateRating("PK",8.5); remove("Dangal");
        System.out.println("\\nAfter update and removal:");forward();
    }
}
