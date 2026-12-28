package day14;
interface Student{
    void study();
}
interface Employee{
    void work();
}
class persons implements Student,Employee{
    public void study(){
        System.out.println("First year student");
    }
    public void work(){
        System.out.println("4 years experience");
    }
}
public class Main5{
    public static void main(String[] args){
        persons p = new persons();
        p.study();
        p.work();
    }
}