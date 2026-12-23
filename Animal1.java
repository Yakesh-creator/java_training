class Animal {
    void eat(){
        System.out.println("Animal is Eating");
    }
}    
class dog extends Animal{
    void barks(){
        System.out.println("Dogs can Bark");
    }
}
class birds extends Animal{
    void chirps(){
        System.out.println("Birds are Chirping");
    }
}
public class Animal1{
    public static void main(String[] args){
        dog d = new dog();
        birds b = new birds();
        d.eat();
        d.barks();
        System.out.println("----------");
        b.eat();
        b.chirps();
    }
}    

