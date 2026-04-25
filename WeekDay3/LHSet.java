
import java.util.LinkedHashSet;

public class LHSet {
    public static void main(String[] args) {
        LinkedHashSet <String> book = new LinkedHashSet<String>();
        book.add("Teja");
        book.add("Anu");
         book.add("Physics");
        book.add("Maths");
        book.add("Biology");
        book.add("Physics");
        System.out.println(book);
    }
}
