public class set_get {

    private int age;
    private String name;
    private int marks;

    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for marks
    public void setMarks(int marks) {
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks");
        } else {
            this.marks = marks;
            System.out.println("Valid marks");
        }
    }

    // Getter for marks
    public int getMarks() {
        return marks;
    }

    public static void main(String[] args) {

        set_get obj = new set_get();

        obj.setName("ABC");
        obj.setAge(20);
        obj.setMarks(85);

        System.out.println("Name: " + obj.getName());
        System.out.println("Age: " + obj.getAge());
        System.out.println("Marks: " + obj.getMarks());
    }
}