
import java.util.ArrayList;

public class Products {
    public static void main(String[] args) {
        ArrayList <String> pdct = new ArrayList < String>();
        pdct.add("Laptop");
        pdct.add("Mouse");
        pdct.add("Keyboard");
        pdct.add("Monitor");
        pdct.add("Headphnes");

        for(String item : pdct){
        System.out.println(item);
        }
    }
}
