public class Main {
    static class Node {
        String text;Node prev,next;
        Node(String s){text=s;}
    }
    static Node head,tail,current;static int size=0;static final int LIMIT=10;
    static void addState(String text){
        if(current!=null){
            current.next=null;tail=current;
        }
        Node x=new Node(text);
        if(head==null)head=tail=current=x;
        else{x.prev=tail;tail.next=x;tail=x;current=x;}
        size++;
        if(size>LIMIT){head=head.next;head.prev=null;size--;}
    }
    static void undo(){
        if(current!=null&&current.prev!=null)current=current.prev;
        else System.out.println("Nothing to undo");
    }
    static void redo(){
        if(current!=null&&current.next!=null)current=current.next;
        else System.out.println("Nothing to redo");
    }
    static void show(){System.out.println("Current text: "+(current==null?"":current.text));}
    static void history(){
        for(Node p=head;p!=null;p=p.next)
            System.out.println((p==current?"-> ":"   ")+p.text);
    }
    public static void main(String[] args){
        addState("Hello");addState("Hello World");addState("Hello World!");
        show();undo();show();undo();show();redo();show();
        System.out.println("\\nHistory:");history();
        addState("New text after undo");
        System.out.println("\\nAfter new edit (redo history is removed):");history();show();
    }
}
