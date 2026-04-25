
import java.util.ArrayList;

public class Salary {
    public static void main(String[] args) {
        ArrayList <Integer> salary = new ArrayList< Integer>();
        salary.add(50000);
        salary.add(60000);
        salary.add(65000);
        salary.add(78000);
        System.out.println(salary);
        System.out.println(salary.set(2,5000));
        System.out.println(salary);
    }
}
