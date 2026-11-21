

public class Strings {
    public static void main(String[] args) {

        System.out.println("EveryThings About Strings In Java !");

        // Multiple Ways to Creates a Strings In Java 

        String name = "Akshay";  // using String literals 

        String rev = "";

        for(int i = name.length()-1;i >= 0;i--) {
            rev += name.charAt(i);
        }
        System.out.println("My Name is : " + name);
        System.out.println("Reverse String Using Loop : " + rev);

        String text = new String("Hello World");  // using String new Keywords Heap  

        StringBuilder hobby = new StringBuilder("coding");  // using StringBuilder 

        String value = "Software Developer";
        StringBuffer designation = new StringBuffer(value).reverse();  // reverse string using StringBuffer

        System.out.println(designation);


        String x = "hello";              // 1. literal → goes into pool
        String y = "hello";              // 2. same literal → reuses pool object
        String z = new String("hello");  // 3. new → always creates heap object

        System.out.println(x == y);      // true  — same pool object
        System.out.println(x == z);      // false — different objects
        System.out.println(x.equals(z)); // true  — same content


        // String Methods In Java 

        String hey = "Hello World";

        // ── 1. LENGTH & EMPTINESS ─────────────────────────────
        System.out.println(hey.length());              // 11    → total characters
        System.out.println(hey.isEmpty());             // false → length == 0?
        System.out.println(hey.isBlank());             // false → only whitespace?

        // ── 2. CHARACTER ACCESS ──────────────────────────────
        System.out.println(hey.charAt(0));             // H     → char at index 0
        System.out.println(hey.charAt(6));             // W     → char at index 6
        System.out.println(hey.charAt(10));            // d     → last char (length-1)

        // ── 3. SEARCHING ─────────────────────────────────────
        System.out.println(hey.indexOf('o'));          // 4     → first 'o'
        System.out.println(hey.indexOf('o', 5));       // 7     → first 'o' after index 5
        System.out.println(hey.lastIndexOf('o'));      // 7     → last 'o'
        System.out.println(hey.indexOf("World"));      // 6     → start of "World"
        System.out.println(hey.indexOf("xyz"));        // -1    → not found

        // ── 4. CONTENT CHECKS ────────────────────────────────
        System.out.println(hey.contains("World"));     // true  → has substring
        System.out.println(hey.contains("world"));     // false → case-sensitive
        System.out.println(hey.startsWith("Hello"));   // true
        System.out.println(hey.endsWith("World"));     // true

        // ── 5. SUBSTRING ─────────────────────────────────────
        System.out.println(hey.substring(6));          // World → from index 6 to end
        System.out.println(hey.substring(0, 5));       // Hello → index 0 to 4 (5 exclusive)

        // ── 6. CASE CONVERSION ───────────────────────────────
        System.out.println(hey.toLowerCase());         // hello world
        System.out.println(hey.toUpperCase());         // HELLO WORLD

        // ── 7. TRIMMING ──────────────────────────────────────
        String padded = "  hi  ";
        System.out.println(padded.trim());             // hi    → removes spaces (old)
        System.out.println(padded.strip());            // hi    → Unicode-aware (Java 11+)
        System.out.println(padded.stripLeading());     // hi    → removes leading
        System.out.println(padded.stripTrailing());    // "  hi" → removes trailing

        // ── 8. REPLACE ───────────────────────────────────────
        System.out.println(hey.replace('o', '0'));     // Hell0 W0rld
        System.out.println(hey.replace("World", "Java")); // Hello Java
        System.out.println(hey.replaceAll("o", "0"));  // Hell0 W0rld (regex)
        System.out.println(hey.replaceFirst("o", "0")); // Hell0 World (regex, first only)

        // ── 9. SPLIT & JOIN ──────────────────────────────────
        String csv = "a,b,c";
        String[] parts = csv.split(",");
        System.out.println(java.util.Arrays.toString(parts)); // [a, b, c]
        System.out.println(String.join("-", parts));   // a-b-c

        // ── 10. COMPARISON ───────────────────────────────────
        String a = "hello";
        String b = "HELLO";
        System.out.println(a.equals(b));               // false → case-sensitive
        System.out.println(a.equalsIgnoreCase(b));     // true  → ignore case
        System.out.println(a.compareTo(b));            // 32    → 'h' - 'H'
        System.out.println(a.compareToIgnoreCase(b));  // 0     → same ignoring case

        // ── 11. == vs .equals() ──────────────────────────────
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        System.out.println(s1 == s2);                  // true  → same pool object
        System.out.println(s1 == s3);                  // false → different objects
        System.out.println(s1.equals(s3));             // true  → same content

        // ── 12. CONVERSION ───────────────────────────────────
        System.out.println(String.valueOf(42));        // 42    → int → String
        System.out.println(Integer.parseInt("42"));    // 42    → String → int
        System.out.println(hey.toCharArray());         // Hello World (char[])
        System.out.println(hey.getBytes().length);     // 11    → byte count

        // ── 13. FORMAT ───────────────────────────────────────
        System.out.println(String.format("%s is %d", "Alice", 30)); // Alice is 30
        System.out.println(String.format("%.2f", 3.14159));         // 3.14
        System.out.println(String.format("%05d", 42));              // 00042

        // ── 14. JAVA 11+ ─────────────────────────────────────
        System.out.println("ab".repeat(3));            // ababab
        System.out.println("line1\nline2".lines().count()); // 2

        // ── 15. INTERN ───────────────────────────────────────
        String heap = new String("hello");
        System.out.println(heap.intern() == "hello");  // true → pool version




        StringBuilder sb = new StringBuilder("hello");

        sb.append(" world");         // "hello world"
        sb.insert(5, ",");           // "hello, world"
        sb.delete(5, 6);             // "hello world"
        sb.deleteCharAt(5);          // "hello world"
        sb.replace(0, 5, "Hi");      // "Hi world"
        sb.reverse();                // "dlrow iH"
        sb.length();                 // 8
        sb.charAt(0);                // 'd'
        sb.indexOf("i");             // 5
        sb.setCharAt(0, 'D');        // "Dlrow iH"
        sb.toString();               // String

        // Chaining
        new StringBuilder()
        .append("Hello")
        .append(" ")
        .append("World")
        .toString();             // "Hello World"



    }
}

//               String                      StringBuilder                    StringBuffer      

//              IMmutable                       Mutable                          Mutable
//            Thread Safe(immutable)            Not Safe                        Thread Safe (synchronized)
//          Slow for many changes              Fastest                        Slower than StringBuilder
//         fixed text,key,constant           Single-Threaded                   Multi-Threaded - String Building