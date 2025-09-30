// MiniSocial.java
import java.io.*; import java.util.*;
public class MiniSocial {
    static final String FILE = "posts.ser";
    static class Post implements Serializable { String id, user, text; int likes=0; List<String> comments=new ArrayList<>(); Post(String u,String t){id=UUID.randomUUID().toString(); user=u; text=t;} public String toString(){ return user+": "+text+" (likes="+likes+")"; } }
    static List<Post> posts = new ArrayList<>();
    @SuppressWarnings("unchecked") static void load(){ try{ ObjectInputStream o=new ObjectInputStream(new FileInputStream(FILE)); posts=(List<Post>)o.readObject(); o.close(); }catch(Exception e){} }
    static void save(){ try{ ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(FILE)); o.writeObject(posts); o.close(); }catch(Exception e){} }
    public static void main(String[] args){ Scanner sc=new Scanner(System.in); load();
        while(true){
            System.out.println("1.Post 2.View 3.Like 4.Comment 5.Exit"); int c=Integer.parseInt(sc.nextLine());
            if(c==1){ System.out.print("User: "); String u=sc.nextLine(); System.out.print("Text: "); String t=sc.nextLine(); posts.add(new Post(u,t)); save(); }
            else if(c==2){ posts.forEach(p->System.out.println(p.id+" -> "+p)); }
            else if(c==3){ System.out.print("Post id: "); String id=sc.nextLine(); posts.stream().filter(p->p.id.equals(id)).findFirst().ifPresent(p->{ p.likes++; save(); }); }
            else if(c==4){ System.out.print("Post id: "); String id=sc.nextLine(); System.out.print("Comment: "); String cm=sc.nextLine(); posts.stream().filter(p->p.id.equals(id)).findFirst().ifPresent(p->{ p.comments.add(cm); save(); }); }
            else break;
        }
    }
}
