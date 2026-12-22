public class constructor {
    String name;
    int age;

  constructor( String n, int a) {
    name = n;
    age = a;
  } 
    
    

    constructor() {
        name = "ABC";
        age = 30;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args) {
        constructor c1 = new constructor("Yakesh",19);
        constructor c2 = new constructor("Yasin",18);
        c1.display();
         c2.display();
    }
} 