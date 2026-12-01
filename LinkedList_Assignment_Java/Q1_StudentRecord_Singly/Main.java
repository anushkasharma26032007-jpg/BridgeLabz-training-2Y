import java.util.Scanner;

public class Main {
    static class Node {
        int roll, age;
        String name, grade;
        Node next;
        Node(int r, String n, int a, String g) {
            roll=r; name=n; age=a; grade=g;
        }
    }
    static Node head;

    static void addBeginning(int r,String n,int a,String g) {
        Node x=new Node(r,n,a,g); x.next=head; head=x;
    }
    static void addEnd(int r,String n,int a,String g) {
        Node x=new Node(r,n,a,g);
        if(head==null){ head=x; return; }
        Node t=head; while(t.next!=null)t=t.next; t.next=x;
    }
    static void addAtPosition(int r,String n,int a,String g,int pos) {
        if(pos<=1){addBeginning(r,n,a,g);return;}
        Node t=head;
        for(int i=1;t!=null && i<pos-1;i++)t=t.next;
        if(t==null){System.out.println("Invalid position");return;}
        Node x=new Node(r,n,a,g); x.next=t.next; t.next=x;
    }
    static void delete(int roll) {
        if(head==null)return;
        if(head.roll==roll){head=head.next;return;}
        Node t=head;
        while(t.next!=null && t.next.roll!=roll)t=t.next;
        if(t.next!=null)t.next=t.next.next;
        else System.out.println("Student not found");
    }
    static Node search(int roll) {
        Node t=head; while(t!=null){if(t.roll==roll)return t;t=t.next;} return null;
    }
    static void updateGrade(int roll,String grade) {
        Node x=search(roll);
        if(x==null)System.out.println("Student not found"); else x.grade=grade;
    }
    static void display() {
        if(head==null){System.out.println("No records");return;}
        Node t=head;
        while(t!=null){
            System.out.println(t.roll+" | "+t.name+" | "+t.age+" | "+t.grade);
            t=t.next;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        addEnd(101,"Aman",19,"A"); addEnd(102,"Riya",20,"B");
        addBeginning(100,"Neha",18,"A");
        addAtPosition(103,"Rahul",19,"B",3);
        System.out.println("Student records:"); display();
        updateGrade(102,"A+");
        System.out.println("\\nAfter updating roll 102:"); display();
        Node x=search(103);
        System.out.println("\\nSearch roll 103: "+(x==null?"Not found":x.name));
        delete(101);
        System.out.println("\\nAfter deleting roll 101:"); display();
        sc.close();
    }
}
