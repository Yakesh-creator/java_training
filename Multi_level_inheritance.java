class multilevel{
    String name = "Yakesh the GOAT";
    void displayname(){
        System.out.println(name);
    }
}
class emp_id extends multilevel{
    void employee(){
        System.out.println(123);
    }
} 
class age extends emp_id{
    void living(){
        System.out.println(18);
    }    
}   
public class Multi_level_inheritance{
    public static void main(String[] args){
        age a = new age();
        a.displayname();
        a.employee();
        a.living();
    }
}  
