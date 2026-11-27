import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.SequencedSet;
import java.util.concurrent.Executors;

public class Java21 {

    // ============================================================
    // Sealed hierarchy — Java 17 (reused for Java 21 examples)
    // ============================================================
    sealed interface Shape permits Circle, Square, Rectangle { }     // Java 17
    record Circle(double radius) implements Shape { }                // Java 16
    record Square(double side) implements Shape { }                  // Java 16
    record Rectangle(double width, double height) implements Shape { } // Java 16

    // Records for pattern examples
    record Point(int x, int y) { }                                   // Java 16
    record ColoredPoint(Point point, String color) { }               // Java 16

    // Helper for sealed switch examples
    static double area(Shape s) {
        return switch (s) {                                          // Java 21
            case Circle c    -> Math.PI * c.radius() * c.radius();
            case Square sq   -> sq.side() * sq.side();
            case Rectangle r -> r.width() * r.height();
        };
    }

    public static void main(String[] args) throws Exception {

        System.out.println("Java 21 Features !");


        // ============================================================
        // 1. Pattern Matching for switch — type patterns
        //    Preview: 17, 18, 19, 20 | STANDARD: Java 21 ⭐
        // ============================================================
        Object obj = "hello";

        String result = switch (obj) {                               // Java 21
            case Integer i -> "int " + i;
            case String s  -> "string " + s;
            case null      -> "null";                                // null case — Java 21
            default        -> "other";
        };
        System.out.println(result);          // string hello


        // ============================================================
        // 2. Guarded patterns with `when`
        //    STANDARD: Java 21 ⭐
        // ============================================================
        Shape shape = new Circle(10);

        String size = switch (shape) {                               // Java 21
            case Circle c when c.radius() > 5 -> "Large circle";     // `when` — Java 21
            case Circle c                     -> "Small circle";
            default                           -> "Other";
        };
        System.out.println(size);            // Large circle


        // ============================================================
        // 3. Exhaustive switch with sealed types — no default needed
        //    sealed: Java 17 | exhaustive switch: Java 21 ⭐
        // ============================================================
        double a = area(new Circle(2));
        System.out.println("Area: " + a);    // Area: 12.566...


        // ============================================================
        // 4. Record Patterns — deconstruct a record
        //    Preview: 19, 20 | STANDARD: Java 21 ⭐
        // ============================================================
        Object pointObj = new Point(3, 4);

        if (pointObj instanceof Point(int x, int y)) {               // Java 21
            System.out.println("x=" + x + ", y=" + y);               // x=3, y=4
        }


        // ============================================================
        // 5. Nested record patterns
        //    STANDARD: Java 21 ⭐
        // ============================================================
        Object colored = new ColoredPoint(new Point(1, 2), "red");

        if (colored instanceof ColoredPoint(Point(int x, int y), String color)) {
            System.out.println("Point (" + x + "," + y + ") is " + color);
            // Point (1,2) is red
        }


        // ============================================================
        // 6. Record patterns in switch
        //    STANDARD: Java 21 ⭐
        // ============================================================
        Object shapeOrPoint = new Point(5, 6);

        String desc = switch (shapeOrPoint) {                        // Java 21
            case Point(int x, int y)   -> "Point at " + x + "," + y;
            case Circle(double radius) -> "Circle r=" + radius;
            default                    -> "Other";
        };
        System.out.println(desc);            // Point at 5,6


        // ============================================================
        // 7. SequencedCollection — getFirst, getLast, reversed
        //    STANDARD: Java 21 ⭐
        // ============================================================
        SequencedCollection<String> list =
                new ArrayList<>(List.of("a", "b", "c"));

        System.out.println(list.getFirst());      // a          (Java 21)
        System.out.println(list.getLast());       // c          (Java 21)
        System.out.println(list.reversed());      // [c, b, a]  (Java 21)

        list.addFirst("start");                   // Java 21
        list.addLast("end");                      // Java 21
        System.out.println(list);                 // [start, a, b, c, end]


        // ============================================================
        // 8. SequencedSet — same methods on sets
        //    STANDARD: Java 21 ⭐
        // ============================================================
        SequencedSet<Integer> set =
                new LinkedHashSet<>(List.of(1, 2, 3));

        System.out.println(set.getFirst());       // 1         (Java 21)
        System.out.println(set.getLast());        // 3         (Java 21)
        System.out.println(set.reversed());       // [3, 2, 1] (Java 21)


        // ============================================================
        // 9. SequencedMap — firstEntry, lastEntry, reversed
        //    STANDARD: Java 21 ⭐
        // ============================================================
        SequencedMap<String, Integer> map = new LinkedHashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);

        System.out.println(map.firstEntry());     // a=1             (Java 21)
        System.out.println(map.lastEntry());      // c=3             (Java 21)
        System.out.println(map.reversed());       // {c=3, b=2, a=1} (Java 21)


        // ============================================================
        // 10. Virtual Threads — create one directly
        //     Preview: 19, 20 | STANDARD: Java 21 ⭐
        // ============================================================
        Thread vThread = Thread.ofVirtual()
                .name("my-virtual")
                .start(() -> System.out.println(
                        "isVirtual: " + Thread.currentThread().isVirtual()));
        vThread.join();                           // isVirtual: true


        // ============================================================
        // 11. Virtual Threads — Executor (one thread per task)
        //     STANDARD: Java 21 ⭐
        // ============================================================
        try (var ex = Executors.newVirtualThreadPerTaskExecutor()) { // Java 21
            for (int i = 1; i <= 3; i++) {
                final int id = i;
                ex.submit(() -> System.out.println(
                    "Task " + id + " isVirtual: "
                    + Thread.currentThread().isVirtual()));
            }
        }
        // Task 1 isVirtual: true
        // Task 2 isVirtual: true
        // Task 3 isVirtual: true


        // ============================================================
        // 12. Virtual Threads — many tasks (tiny demo)
        //     STANDARD: Java 21 ⭐
        // ============================================================
        try (var ex = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10_000; i++) {
                ex.submit(() -> { /* pretend I/O */ });
            }
        }
        System.out.println("10,000 virtual threads done");


        // ============================================================
        // 13. Math.clamp — clamp a value into a range
        //     STANDARD: Java 21 ⭐
        // ============================================================
        System.out.println(Math.clamp(150, 0, 100));   // 100   (Java 21)
        System.out.println(Math.clamp(-5,  0, 100));   // 0     (Java 21)
        System.out.println(Math.clamp(50,  0, 100));   // 50    (Java 21)


        // ============================================================
        // Preview features (Java 21) — need --enable-preview
        // NOT compiled here. Shown as comments only.
        // ============================================================

        // String Templates (preview — Java 21):
        //   String name = "Alice";
        //   String msg = STR."Hello, \{name}!";

        // Unnamed Classes & Instance main (preview — Java 21):
        //   void main() { System.out.println("hi"); }

        // Structured Concurrency (preview — Java 21):
        //   try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
        //       var a = scope.fork(() -> task1());
        //       var b = scope.fork(() -> task2());
        //       scope.join().throwIfFailed();
        //   }

        // Scoped Values (preview — Java 21):
        //   static final ScopedValue<String> USER = ScopedValue.newInstance();
        //   ScopedValue.where(USER, "alice").run(() -> USER.get());
    }
}