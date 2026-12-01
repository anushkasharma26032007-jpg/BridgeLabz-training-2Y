public class Main {
    static class Node {
        String name; int id,quantity; double price; Node next;
        Node(String n,int i,int q,double p){name=n;id=i;quantity=q;price=p;}
    }
    static Node head;
    static void addBeginning(String n,int id,int q,double p){Node x=new Node(n,id,q,p);x.next=head;head=x;}
    static void addEnd(String n,int id,int q,double p){
        Node x=new Node(n,id,q,p);if(head==null){head=x;return;}
        Node t=head;while(t.next!=null)t=t.next;t.next=x;
    }
    static void addAtPosition(String n,int id,int q,double p,int pos){
        if(pos<=1){addBeginning(n,id,q,p);return;}
        Node t=head;for(int i=1;t!=null&&i<pos-1;i++)t=t.next;
        if(t==null){System.out.println("Invalid position");return;}
        Node x=new Node(n,id,q,p);x.next=t.next;t.next=x;
    }
    static void remove(int id){
        if(head==null)return;if(head.id==id){head=head.next;return;}
        Node t=head;while(t.next!=null&&t.next.id!=id)t=t.next;
        if(t.next==null)System.out.println("Item not found");else t.next=t.next.next;
    }
    static Node search(int id,String name){
        for(Node t=head;t!=null;t=t.next)
            if(t.id==id||t.name.equalsIgnoreCase(name))return t;
        return null;
    }
    static void updateQuantity(int id,int q){
        Node x=search(id,"");if(x==null)System.out.println("Item not found");else x.quantity=q;
    }
    static double totalValue(){
        double sum=0;for(Node t=head;t!=null;t=t.next)sum+=t.price*t.quantity;return sum;
    }
    static void sortByName(boolean ascending){
        for(Node a=head;a!=null;a=a.next)for(Node b=a.next;b!=null;b=b.next){
            boolean swap=ascending?a.name.compareToIgnoreCase(b.name)>0:a.name.compareToIgnoreCase(b.name)<0;
            if(swap){String n=a.name;a.name=b.name;b.name=n;int id=a.id;a.id=b.id;b.id=id;
                int q=a.quantity;a.quantity=b.quantity;b.quantity=q;double p=a.price;a.price=b.price;b.price=p;}
        }
    }
    static void sortByPrice(boolean ascending){
        for(Node a=head;a!=null;a=a.next)for(Node b=a.next;b!=null;b=b.next){
            boolean swap=ascending?a.price>b.price:a.price<b.price;
            if(swap){String n=a.name;a.name=b.name;b.name=n;int id=a.id;a.id=b.id;b.id=id;
                int q=a.quantity;a.quantity=b.quantity;b.quantity=q;double p=a.price;a.price=b.price;b.price=p;}
        }
    }
    static void display(){for(Node t=head;t!=null;t=t.next)System.out.println(t.id+" | "+t.name+" | Qty "+t.quantity+" | Rs."+t.price);}
    public static void main(String[] args){
        addEnd("Pen",11,20,10);addEnd("Book",12,5,60);addBeginning("Bag",10,2,500);
        System.out.println("Inventory:");display();
        updateQuantity(11,30);
        Node x=search(12,"");System.out.println("\\nSearch ID 12: "+(x==null?"Not found":x.name));
        System.out.println("Total inventory value: Rs."+totalValue());
        sortByName(true);System.out.println("\\nSorted by name ascending:");display();
        sortByPrice(false);System.out.println("\\nSorted by price descending:");display();
        remove(10);System.out.println("\\nAfter removing ID 10:");display();
    }
}
