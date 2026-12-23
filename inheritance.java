class College {
    String College="NGP college";
    void displayCollege(){
        System.out.println(College);
    }
}    
class Student extends College{

 }
class Teacher extends College{

}
public class inheritance{
    public static void main(String[] args){
        Student s1= new Student();
        College c1= new College();
        s1.displayCollege();
        c1.displayCollege();
    }
    
}