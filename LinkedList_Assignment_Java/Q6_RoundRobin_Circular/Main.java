public class Main {
    static class Node {
        int id,burst,remaining,priority;Node next;
        Node(int i,int b,int p){id=i;burst=b;remaining=b;priority=p;}
    }
    static Node head,tail;
    static void addProcess(int id,int burst,int priority){
        Node x=new Node(id,burst,priority);
        if(head==null){head=tail=x;x.next=head;}
        else{tail.next=x;tail=x;tail.next=head;}
    }
    static void display(){
        if(head==null){System.out.println("No processes");return;}
        Node p=head;do{System.out.print("P"+p.id+"(remaining="+p.remaining+") ");p=p.next;}while(p!=head);
        System.out.println();
    }
    static void remove(Node target){
        if(head==null)return;
        if(head==tail){head=tail=null;return;}
        Node prev=tail,p=head;
        do{
            if(p==target){
                prev.next=p.next;if(p==head)head=p.next;if(p==tail)tail=prev;
                tail.next=head;return;
            }
            prev=p;p=p.next;
        }while(p!=head);
    }
    static void schedule(int quantum){
        if(head==null||quantum<=0)return;
        int n=0;Node p=head;do{n++;p=p.next;}while(p!=head);
        int[] completion=new int[1000];int[] burst=new int[1000];
        p=head;do{if(p.id<1000)burst[p.id]=p.burst;p=p.next;}while(p!=head);
        int time=0;
        while(head!=null){
            Node current=head;
            do{
                int run=Math.min(quantum,current.remaining);
                current.remaining-=run;time+=run;
                System.out.println("Process P"+current.id+" executes for "+run+" units.");
                Node next=current.next;
                if(current.remaining==0){
                    if(current.id<1000)completion[current.id]=time;
                    remove(current);
                }
                current= (head==null)?null:next;
                if(current!=null && !isInList(current))current=head;
            }while(current!=null && current!=head);
            System.out.print("Queue after round: ");display();
        }
        double totalWT=0,totalTAT=0;
        System.out.println("\\nProcess | Burst | Waiting | Turnaround");
        for(int i=0;i<1000;i++)if(burst[i]>0){
            int tat=completion[i],wt=tat-burst[i];totalTAT+=tat;totalWT+=wt;
            System.out.println("P"+i+" | "+burst[i]+" | "+wt+" | "+tat);
        }
        System.out.println("Average waiting time = "+(totalWT/n));
        System.out.println("Average turnaround time = "+(totalTAT/n));
    }
    static boolean isInList(Node x){
        if(head==null)return false;Node p=head;
        do{if(p==x)return true;p=p.next;}while(p!=head);return false;
    }
    public static void main(String[] args){
        addProcess(1,5,1);addProcess(2,4,2);addProcess(3,2,1);
        System.out.println("Initial queue:");display();
        schedule(2);
    }
}
