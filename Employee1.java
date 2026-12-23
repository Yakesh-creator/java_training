class Employee {
    String name = "Yasin";
    int emp_id=101;
    int salary =1000;
    void displayEmployee(){
        System.out.println("Name: "+name);
        System.out.println("Employee Id: "+emp_id);
        System.out.println("salary: "+salary);
    }
}    
class developer extends Employee{

}    
class Manager extends Employee{

}
public class Employee1{
    public static void main(String[] args){
        developer d1=new developer();
        Manager m1= new Manager();
        d1.displayEmployee();
        m1.displayEmployee();


    }
}