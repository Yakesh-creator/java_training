public class type_conversion {
    public static void main(String[] args) {
        // Implicit type conversion
        float a = 10.98f;
        double b =  a;
        System.out.println(a);
        System.out.println(b);
        // Explicit type conversion
        double c = 100.675;
        int d = (int) c;
        System.out.println(c);
        System.out.println(d);

    }
}