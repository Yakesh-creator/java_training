public class string_builder {
        public static void main(String[] args) {

        // Creating StringBuilder
        StringBuilder sb = new StringBuilder("Hello");

        System.out.println("Original String: " + sb);

        // 1. append()
        sb.append(" World");
        System.out.println("After append: " + sb);

        // 2. insert()
        sb.insert(5, " Java");
        System.out.println("After insert: " + sb);

        // 3. delete()
        sb.delete(5, 10);
        System.out.println("After delete: " + sb);

        // 4. replace()
        sb.replace(0, 5, "Hi");
        System.out.println("After replace: " + sb);

        // 5. charAt()
        System.out.println("Character at index 1: " + sb.charAt(1));

        // 6. length()
        System.out.println("Length: " + sb.length());

        // 7. reverse()
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // 8. toString()
        String result = sb.toString();
        System.out.println("Converted String: " + result);
    }
}

