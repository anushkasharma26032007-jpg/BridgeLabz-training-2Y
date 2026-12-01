public class Main {
    static class Node {
        String title,author,genre;int id;boolean available;Node prev,next;
        Node(String t,String a,String g,int i,boolean av){title=t;author=a;genre=g;id=i;available=av;}
    }
    static Node head,tail;
    static void addBeginning(String t,String a,String g,int id,boolean av){
        Node x=new Node(t,a,g,id,av);if(head==null)head=tail=x;
        else{x.next=head;head.prev=x;head=x;}
    }
    static void addEnd(String t,String a,String g,int id,boolean av){
        Node x=new Node(t,a,g,id,av);if(tail==null)head=tail=x;
        else{tail.next=x;x.prev=tail;tail=x;}
    }
    static void addAtPosition(String t,String a,String g,int id,boolean av,int pos){
        if(pos<=1){addBeginning(t,a,g,id,av);return;}
        Node p=head;for(int i=1;p!=null&&i<pos-1;i++)p=p.next;
        if(p==null){System.out.println("Invalid position");return;}
        if(p==tail){addEnd(t,a,g,id,av);return;}
        Node x=new Node(t,a,g,id,av);x.next=p.next;x.prev=p;p.next.prev=x;p.next=x;
    }
    static void remove(int id){
        Node p=head;while(p!=null&&p.id!=id)p=p.next;
        if(p==null){System.out.println("Book not found");return;}
        if(p==head)head=p.next;else p.prev.next=p.next;
        if(p==tail)tail=p.prev;else p.next.prev=p.prev;
    }
    static void search(String key){
        boolean found=false;
        for(Node p=head;p!=null;p=p.next)
            if(p.title.equalsIgnoreCase(key)||p.author.equalsIgnoreCase(key)){show(p);found=true;}
        if(!found)System.out.println("Book not found");
    }
    static void updateAvailability(int id,boolean status){
        for(Node p=head;p!=null;p=p.next)if(p.id==id){p.available=status;return;}
        System.out.println("Book not found");
    }
    static void show(Node p){System.out.println(p.id+" | "+p.title+" | "+p.author+" | "+p.genre+" | "+(p.available?"Available":"Issued"));}
    static void forward(){for(Node p=head;p!=null;p=p.next)show(p);}
    static void reverse(){for(Node p=tail;p!=null;p=p.prev)show(p);}
    static int count(){int c=0;for(Node p=head;p!=null;p=p.next)c++;return c;}
    public static void main(String[] args){
        addEnd("Wings of Fire","A.P.J. Abdul Kalam","Biography",1,true);
        addBeginning("The Alchemist","Paulo Coelho","Fiction",2,true);
        addAtPosition("1984","George Orwell","Dystopian",3,false,2);
        System.out.println("Forward:");forward();
        updateAvailability(1,false);remove(3);
        System.out.println("\\nReverse after update/removal:");reverse();
        System.out.println("Total books: "+count());
        System.out.println("\\nSearch author Paulo Coelho:");search("Paulo Coelho");
    }
}
