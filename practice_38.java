import java.util.ArrayList;

public class practice_38 {
    public static void main(String[] args) {

        ArrayList<Object> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add("Hello");
        list.add(30);
        list.add("Java");
        list.add(40);

        int sum = 0;
        int count = 0;

        for (Object obj : list) {
            try {
                int num = (Integer) obj;
                sum = sum + num;
                count++;
            }
            catch (ClassCastException e) {
                System.out.println("String found. Skipping: " + obj);
            }
        }

        double average = (double) sum / count;

        System.out.println("List: " + list);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }
}