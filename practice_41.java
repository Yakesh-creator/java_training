import java.util.HashSet;
public class practice_41{
    public static void main(String[] args){
        HashSet<String> courses=new HashSet<>();
        System.out.println("Enter five course names:");
        
        courses.add("Java");
        courses.add("Python");
        courses.add("C++");
        courses.add("JavaScript");
        courses.add("HTML");
        
        System.out.println("Courses entered:\n" + courses);
        courses.remove("Java");
        System.out.println("\nCourses after removing 'Java':\n" + courses);
        System.out.println("Number of courses entered: " + courses.size());
    }
}
