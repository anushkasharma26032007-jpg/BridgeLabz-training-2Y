public class Main {
    static class Node {
        int ticketId,seat;String customer,movie,bookingTime;Node next;
        Node(int id,String c,String m,int s,String time){
            ticketId=id;customer=c;movie=m;seat=s;bookingTime=time;
        }
    }
    static Node head,tail;
    static void addTicket(int id,String customer,String movie,int seat,String time){
        Node x=new Node(id,customer,movie,seat,time);
        if(head==null){head=tail=x;x.next=head;}
        else{tail.next=x;tail=x;tail.next=head;}
    }
    static void removeTicket(int id){
        if(head==null){System.out.println("No bookings");return;}
        Node p=head,prev=tail;
        do{
            if(p.ticketId==id){
                if(head==tail){head=tail=null;return;}
                prev.next=p.next;if(p==head)head=p.next;if(p==tail)tail=prev;
                tail.next=head;return;
            }
            prev=p;p=p.next;
        }while(p!=head);
        System.out.println("Ticket not found");
    }
    static void display(){
        if(head==null){System.out.println("No booked tickets");return;}
        Node p=head;
        do{System.out.println(p.ticketId+" | "+p.customer+" | "+p.movie+" | Seat "+p.seat+" | "+p.bookingTime);p=p.next;}
        while(p!=head);
    }
    static void search(String key){
        if(head==null)return;boolean found=false;Node p=head;
        do{
            if(p.customer.equalsIgnoreCase(key)||p.movie.equalsIgnoreCase(key)){
                System.out.println("Found ticket: "+p.ticketId+" for "+p.customer);found=true;
            }p=p.next;
        }while(p!=head);
        if(!found)System.out.println("Ticket not found");
    }
    static int count(){
        if(head==null)return 0;int c=0;Node p=head;
        do{c++;p=p.next;}while(p!=head);return c;
    }
    public static void main(String[] args){
        addTicket(501,"Aman","Dangal",12,"10:30 AM");
        addTicket(502,"Riya","3 Idiots",15,"11:00 AM");
        addTicket(503,"Neha","Dangal",16,"11:15 AM");
        System.out.println("All tickets:");display();
        System.out.println("\\nSearch movie Dangal:");search("Dangal");
        System.out.println("\\nTotal booked tickets: "+count());
        removeTicket(502);System.out.println("\\nAfter cancelling ticket 502:");display();
        System.out.println("Total booked tickets: "+count());
    }
}
