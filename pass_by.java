public class pass_by {
    static void change(int x) {
        x = 20;
        System.out.println("Indside Method:" + x);

    }
    public static void main(String[] args) {
        int a = 10;
         System.out.println("Before Method:" + a);
         change(a);
        System.out.println("After Method:" + a);
 

    }
}
