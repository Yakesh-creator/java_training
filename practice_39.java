import java.util.ArrayList;
import java.util.ListIterator;

public class practice_39 {
    public static void main(String[] args) {

        ArrayList<String> sub = new ArrayList<>();

        sub.add("Tamil");
        sub.add("English");
        sub.add("Maths");
        sub.add("Science");
        sub.add("Social");

        ListIterator<String> itr = sub.listIterator();

        // Forward order
        System.out.println("Forward order:");

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // Backward order
        System.out.println("Backward order:");

        while (itr.hasPrevious()) {
            System.out.println(itr.previous());
        }
    }
}