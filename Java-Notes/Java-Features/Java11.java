import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.ref.Cleaner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Stream;

public class Java11 {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        
        System.out.println("Java 11 Features !");


        // Java 9 - 4 Features !

        // 1. immutable collections -- List.of(), Set.of(), Map.of()
        // Create immutable collections in one line. Used everywhere in modern Java.

        List<String> names = List.of("Alice", "Bob", "Charlie");
        Set<Integer> nums = Set.of(1, 2, 3);
        Map<String, Integer> ages = Map.of("Alice", 30, "Bob", 25);

        Map<String, Integer> name = Map.of("Akshay", 23, "Vinay", 25, "Rahul", 45);

        // names.add("X");   // ❌ UnsupportedOperationException


        // 2. private methods in Interfaces 

        //  private int log(int result) {         // helper, not inherited
        //    System.out.println("result = " + result);
        //    return result;
        //  }

        // No more duplicated code across default methods. Private = not visible to implementors.

        // 3. try-with-resources with existing variable

        // BufferedReader br = new BufferedReader(new FileReader("file.txt"));

        // try (br) {                         // ✅ Java 9 — no re-declaration needed
        //     System.out.println(br.readLine());
        // }
        // br auto-closed

        // Before Java 9, you had to re-declare inside try(...).

        // 4. Stream API additions — takeWhile, dropWhile

        Stream.of(1, 2, 3, 4, 5, 6, 1, 2)
        .takeWhile(n -> n < 4)
        .forEach(System.out::println);      // 1 2 3

        Stream.of(1, 2, 3, 4, 5, 6)
        .dropWhile(n -> n < 4)
        .forEach(System.out::println);      // 4 5 6

        // takeWhile = take until first failure. dropWhile = skip until first failure. Unlike filter, they stop at the first failure — efficient for sorted/prefix data.


        // Java 10 - 2 Feature

        // 1. var — local variable type inference 

        // Before
        Map<String, List<Integer>> map = new HashMap<String, List<Integer>>();

        // Java 10
        var student = new HashMap<String, List<Integer>>();   // inferred

        var list = new ArrayList<String>();      // ArrayList<String>
        var Name = "Alice";                       // String
        for (var item : list) { }                 // String
        try (var br = new BufferedReader(new FileReader("f.txt"))) { }

        // ✅ Local variables only (not fields, params, return types)
        // ✅ Must have initializer (var x; ❌)
        // ✅ Can't be null (var x = null; ❌)


        // 2. List.copyOf() (Java 10) - Immutable copy of an existing collection.
        // Immutable copy of an existing collection.

        List<String> mutable = new ArrayList<>(List.of("a", "b"));
        List<String> immutable = List.copyOf(mutable);

        mutable.add("c");
        System.out.println(immutable);    // [a, b] — unchanged

        // Different from List.of(...) — copies an existing collection instead of taking varargs.




        // Java 11 Features !

        // 1. New Strings Methods - isBlank(), .lines(), .strip(), .repeat()

        // isBlank — empty or whitespace-only
        "".isBlank();           // true
        "   ".isBlank();        // true

        // lines — stream of lines
        "line1\nline2\nline3".lines().forEach(System.out::println);

        // strip — Unicode-aware trim (better than trim())
        "  hello  ".strip();           // "hello"
        "\u2003hi\u2003".strip();      // "hi" — trim() wouldn't remove em-space

        // repeat
        "ab".repeat(3);         // "ababab"
        "-".repeat(20);         // "--------------------"


        // 2. Files.readString() and Files.writeString() 
        // Read/write an entire file in one line.

        try {
            // Create/overwrite
            Path out = Path.of("out.txt");
            Files.writeString(out, "Hello, World!");
    
            // Read back
            String content = Files.readString(out);
            System.out.println(content);        // Hello, World!
    
            // Create + append
            Path log = Path.of("log.txt");
            Files.writeString(log, "line 1\n",
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            Files.writeString(log, "line 2\n",
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    
            // Create a brand-new file only if absent
            Path cfg = Path.of("config.cfg");
            if (Files.notExists(cfg)) {
                Files.writeString(cfg, "debug=true\n", StandardOpenOption.CREATE_NEW);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }


        // 3. Optional.isEmpty() - Cleaner than !isPresent().

        Optional<String> opt = Optional.empty();

        // Before
        // if (!opt.isPresent()) { ... }

        // Java 11
        // if (opt.isEmpty()) { ... }

        // 4. 10. Run .java directly — java Hello.java - No more javac step for quick scripts.

        // Private Methods in Interfaces
        interface Animals {
            private void sound() {
                System.out.println("Animals Sounds are differents !");
            }
        }

        // Try-With-Resources Improvement

        Scanner sc = new Scanner(System.in);

        // ... use it ...

        sc.close(); // easy to forget, or skipped if an error happens

        // Anything inside ( ) must implement AutoCloseable (Scanner, FileReader, BufferedReader, etc. do).

        try (Scanner obj = new Scanner(System.in)) {
            System.out.println("Enter Your Name : ");
            String Names = obj.next();
            System.out.println("My Name is " + Names);
        } catch (Exception e) {
            // TODO: handle exception
        }
         // No ,need to closed manually ,automatically closed here
        
        


        





    }
}
