
import java.util.LinkedList;

public class Customer {
    public static void main(String[] args) {
        LinkedList <String> cust = new LinkedList < String>();
        cust.add("Tej");
        cust.add("Anu");
        cust.add("Vaishu");
        cust.add("Shu");
        System.out.println(cust);
        cust.removeFirst();
        System.out.println(cust);


    }
}
