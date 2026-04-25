
import java.util.LinkedList;

public class FirstLast {
    public static void main(String[] args) {
        LinkedList <String> tasks = new LinkedList<String>();
        tasks.add("Reading books");
        tasks.add("Singing song");
        tasks.add("Runner is running");
        tasks.add("Dancer is Good");
        System.out.println(tasks.getFirst());
        System.out.println(tasks.getLast());
    }
}
