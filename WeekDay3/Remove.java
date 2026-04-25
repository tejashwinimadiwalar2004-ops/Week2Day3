
import java.util.LinkedList;

public class Remove {
    public static void main(String[] args) {
        LinkedList <String> task = new LinkedList <String>();
        task.add("Teja");
        task.add("Anu");
        task.add("Pooja");
        System.out.println(task);
        System.out.println(task.removeLast());
        System.out.println(task);

    }
}
