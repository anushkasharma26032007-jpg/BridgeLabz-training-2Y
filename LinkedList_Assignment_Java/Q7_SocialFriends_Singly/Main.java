import java.util.ArrayList;

public class Main {
    static class User {
        int id,age;String name;ArrayList<Integer> friends=new ArrayList<>();User next;
        User(int i,String n,int a){id=i;name=n;age=a;}
    }
    static User head;
    static void addUser(int id,String name,int age){
        User x=new User(id,name,age);if(head==null){head=x;return;}
        User p=head;while(p.next!=null)p=p.next;p.next=x;
    }
    static User findUser(int id){
        for(User p=head;p!=null;p=p.next)if(p.id==id)return p;return null;
    }
    static User findByName(String name){
        for(User p=head;p!=null;p=p.next)if(p.name.equalsIgnoreCase(name))return p;return null;
    }
    static void addFriend(int id1,int id2){
        User a=findUser(id1),b=findUser(id2);
        if(a==null||b==null){System.out.println("User not found");return;}
        if(!a.friends.contains(id2))a.friends.add(id2);
        if(!b.friends.contains(id1))b.friends.add(id1);
    }
    static void removeFriend(int id1,int id2){
        User a=findUser(id1),b=findUser(id2);
        if(a!=null)a.friends.remove(Integer.valueOf(id2));
        if(b!=null)b.friends.remove(Integer.valueOf(id1));
    }
    static void showFriends(int id){
        User u=findUser(id);if(u==null){System.out.println("User not found");return;}
        System.out.println("Friends of "+u.name+":");
        for(int fid:u.friends){User f=findUser(fid);if(f!=null)System.out.println(f.id+" "+f.name);}
    }
    static void mutualFriends(int id1,int id2){
        User a=findUser(id1),b=findUser(id2);if(a==null||b==null)return;
        System.out.println("Mutual friends:");
        for(int id:a.friends)if(b.friends.contains(id)){User f=findUser(id);if(f!=null)System.out.println(f.name);}
    }
    static void countFriends(){
        for(User p=head;p!=null;p=p.next)System.out.println(p.name+": "+p.friends.size()+" friends");
    }
    public static void main(String[] args){
        addUser(1,"Aman",20);addUser(2,"Riya",19);addUser(3,"Neha",20);addUser(4,"Karan",21);
        addFriend(1,2);addFriend(1,3);addFriend(2,3);addFriend(2,4);
        showFriends(1);
        System.out.println("\\n");mutualFriends(1,2);
        System.out.println("\\nFriend counts:");countFriends();
        removeFriend(1,3);System.out.println("\\nAfter removing friendship 1-3:");showFriends(1);
        User x=findByName("Riya");System.out.println("\\nSearch Riya: "+(x==null?"Not found":x.id));
    }
}
