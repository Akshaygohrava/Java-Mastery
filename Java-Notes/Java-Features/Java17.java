import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java17 {
    public static void main(String[] args) {

        System.out.println("Java 12 - 17 Features !");


        // ============================================================
        // Java 12 — Small but useful
        // ============================================================

        // 1. String.indent() — adjust indentation of every line
        String text = "line1\nline2\nline3";
        System.out.println(text.indent(4));
        //     line1
        //     line2
        //     line3

        // 2. String.transform() — apply a function to the string
        String result = "hello".transform(s -> s.toUpperCase() + "!");
        System.out.println(result);                 // HELLO!

        // 3. Collectors.teeing() — combine two collectors in ONE stream pass
        record MinMax(int min, int max) {}
        MinMax mm = Stream.of(3, 1, 4, 1, 5, 9, 2, 6)
                .collect(Collectors.teeing(
                        Collectors.minBy(Integer::compare),
                        Collectors.maxBy(Integer::compare),
                        (min, max) -> new MinMax(min.get(), max.get())
                ));
        System.out.println(mm);                     // MinMax[min=1, max=9]


        // ============================================================
        // Java 13 — Text Blocks (preview) — finalized in Java 15
        // ============================================================
        // See Java 15 section below for the final syntax.


        // ============================================================
        // Java 14 — Switch Expressions (standard) + Helpful NPE
        // ============================================================

        // 4. Switch Expressions — return a value, no break, no fall-through
        int day = 3;
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7          -> "Weekend";
            default            -> "Unknown";
        };
        System.out.println(dayType);                // Weekday

        // 5. Switch with yield — for multi-statement branches
        int numLetters = switch (day) {
            case 1, 5, 7 -> 6;
            default -> {
                System.out.println("Calculating...");
                yield day * 2;                      // yield returns from switch
            }
        };
        System.out.println(numLetters);             // Calculating... → 6

        // 6. Helpful NullPointerExceptions — JVM tells you EXACTLY what was null
        // (just a JVM flag, no code change — enabled by default since Java 14)
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("NPE message: " + e.getMessage());
            // "Cannot invoke \"String.length()\" because \"s\" is null"
        }


        // ============================================================
        // Java 15 — Text Blocks (standard)
        // ============================================================

        // 7. Text Blocks — multi-line strings without escapes
        String json = """
                {
                    "name": "Alice",
                    "age": 30
                }
                """;
        System.out.println(json);

        // 8. String.formatted() — shortcut for String.format
        String msg = "Hello, %s! You are %d years old.".formatted("Alice", 30);
        System.out.println(msg);                    // Hello, Alice! You are 30 years old.


        // ============================================================
        // Java 16 — Records (standard) + Pattern Matching for instanceof
        // ============================================================

        // 9. Records — immutable data carriers in ONE line
        // (record MinMax already declared above — that's a record!)
        record Point(int x, int y) { }
        Point p = new Point(3, 4);
        System.out.println(p.x() + ", " + p.y());   // 3, 4
        System.out.println(p);                       // Point[x=3, y=4]
        // p.x = 10;                                 // ❌ no setters — immutable

        // 10. Pattern Matching for instanceof — no manual cast
        Object obj = "hello";
        if (obj instanceof String str) {             // str is auto-cast
            System.out.println(str.length());        // 5
        }

        // 11. Stream.toList() — shorter than collect(Collectors.toList())
        List<String> upper = List.of("a", "b", "c").stream()
                .map(String::toUpperCase)
                .toList();                           // ✅ Java 16
        System.out.println(upper);                   // [A, B, C]


        // ============================================================
        // Java 17 — Sealed Classes (standard) — the BIG one
        // ============================================================

        // 12. Sealed classes — restrict who can extend
        // (see the sealed interface at the bottom of this file)
        Shape circle = new Circle(2);
        Shape square = new Square(3);
        System.out.println(area(circle));            // ~12.57
        System.out.println(area(square));            // 9.0

        // 13. Pattern Matching for switch — preview in 17, standard in 21
        // (Preview in 17 — compiled with --enable-preview)
        // String description = switch (shape) {
        //     case Circle c   -> "circle with radius " + c.radius();
        //     case Square s   -> "square with side " + s.side();
        // };
        // System.out.println(description);


        // ============================================================
        // Summary of Java 12-17 features
        // ============================================================
    }

    // Sealed hierarchy — used by the code above
    sealed interface Shape permits Circle, Square, Rectangle { }

    record Circle(double radius) implements Shape { }
    record Square(double side) implements Shape { }
    non-sealed class Rectangle implements Shape { }   // open for further extension

    // Pattern matching in action — no cast needed
    static double area(Shape s) {
        if (s instanceof Circle c)   return Math.PI * c.radius() * c.radius();
        if (s instanceof Square sq)  return sq.side() * sq.side();
        return 0;
    }
}


// The 5 Features That Actually Matter 
// If you only remember 5 things from Java 12–17, remember these:

// 1. Records — replace 30 lines of boilerplate with 1
// record Point(int x, int y) { }

// 2. Pattern matching for instanceof — no manual cast
if (obj instanceof String s) {
    System.out.println(s.length());
}

// 3. Switch expressions — no break, returns value
int day = 5;
String type = switch (day) {
    case 1, 2, 3, 4, 5 -> "Weekday";
    case 6, 7          -> "Weekend";
    default            -> "Unknown";
};

// 4. Text blocks — multi-line strings

    // String json = """
    // { "name": "Alice" }
    // """;

// 5. Sealed classes — restrict who can extend
// sealed interface Shape permits Circle, Square { }

// These 5 are used every day in modern Java code. Everything else (teeing, indent, transform, formatted) is nice-to-have but rare.