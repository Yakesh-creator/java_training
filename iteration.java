import java.util.*;
public class iteration {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Adhith");
        students.add("Ashwin");
        students.add("Abhinav");
        students.add("Dev Abinath");
        students.add("Dhraneesh");
        students.add("Dhiyanesh");
        students.add("Yakesh");

        
        Iterator<String> itr = students.iterator();
        while (itr.hasNext()) {
            String name = itr.next();
            if(name.equals("Dhiyanesh")){
                itr.remove();

            }
        }
        System.out.println("Updated Student list");
        System.out.println(students);
        

    
    }
}
