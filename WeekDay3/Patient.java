
import java.util.LinkedList;

public class Patient {
    public static void main(String[] args) {
        LinkedList <String> pat = new LinkedList<String>();
        pat.add("Teja");
        pat.add("anu");
        pat.add("Vaishu");
        pat.add("Vaibhu");
        System.out.println(pat);
        pat.addFirst("Vaibhu");
        System.out.println(pat);
    }
}
