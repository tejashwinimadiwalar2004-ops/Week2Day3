
import java.util.ArrayList;

public class Contains {
  public static void main(String[] args) {
      ArrayList <String> names = new ArrayList< String>();
      names.add("Teja");
      names.add("Anu");
      names.add("Rahul");
      System.out.println(names);
      System.out.println(names.contains("Rahul"));
  }
}