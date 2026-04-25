
import java.util.LinkedList;

public class LinkList {
    public static void main(String[] args) {
        LinkedList <String> people = new LinkedList <String>();
        people.add("Teja");
        people.add("Anu");
        people.add("Saran");
        System.out.println(people);
        people.addFirst("Vaishu");
        System.out.println(people);
        people.addLast("Mahantu Manju");
        System.out.println(people);
        
    }
}
