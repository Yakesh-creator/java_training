 import java.util.Scanner;
 public class string_searching {
      public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get String input
        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        // Get word to search
        System.out.println("Enter a word to search:");
        String word = sc.nextLine();

        // 1. indexOf()
        System.out.println("\n1. indexOf()");
        System.out.println("First occurrence: " + str.indexOf(word));

        // 2. lastIndexOf()
        System.out.println("\n2. lastIndexOf()");
        System.out.println("Last occurrence: " + str.lastIndexOf(word));

        // 3. contains()
        System.out.println("\n3. contains()");
        System.out.println("Word exists: " + str.contains(word));

        // 4. startsWith()
        System.out.println("\n4. startsWith()");
        System.out.println("Starts with word: " + str.startsWith(word));

        // 5. endsWith()
        System.out.println("\n5. endsWith()");
        System.out.println("Ends with word: " + str.endsWith(word));

        sc.close();
    }
}


