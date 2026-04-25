import java.util.ArrayList;

public class Order {
   public static void main(String[] args) {
       ArrayList <String> order = new ArrayList< String>();
       order.add("Order101");
       order.add("Order102");
       order.add("Order103");
       order.add("Order104");
       System.out.println(order);
       order.remove("Order102");
       System.out.println(order);
   }

}




