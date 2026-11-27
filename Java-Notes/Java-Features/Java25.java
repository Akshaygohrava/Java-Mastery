import java.util.List;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public class Java25 {

    // Java 25: Scoped Value (standard)
    static final ScopedValue<String> USER = ScopedValue.newInstance();

    // Helper classes for Java 25 examples
    static class Number {
        Number(int value) { }
    }

    // Java 25: Flexible Constructor Bodies — validation before super()
    static class PositiveNumber extends Number {
        PositiveNumber(int value) {
            if (value <= 0) {
                throw new IllegalArgumentException("Must be positive");
            }
            super(value);   // validation BEFORE super() — allowed in Java 25
        }
    }

    public static void main(String[] args) {

        System.out.println("=== Java 22, 24, 25 Standard Features ===\n");


        // ============================================================
        // Java 22: Unnamed Variables (_) — standard
        // ============================================================
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException _) {
            System.out.println("22: parse failed (ignored exception object)");
        }

        // Also works in lambdas
        List.of("a", "b").forEach(_ -> System.out.println("22: forEach with _"));


        // ============================================================
        // Java 24: Stream Gatherers — standard
        // ============================================================

        // Fixed windows of 3
        List<List<Integer>> fixed = Stream.of(1, 2, 3, 4, 5, 6)
                .gather(Gatherers.windowFixed(3))
                .toList();
        System.out.println("24 windowFixed: " + fixed);       // [[1, 2, 3], [4, 5, 6]]

        // Sliding windows of 3
        List<List<Integer>> sliding = Stream.of(1, 2, 3, 4, 5)
                .gather(Gatherers.windowSliding(3))
                .toList();
        System.out.println("24 windowSliding: " + sliding);   // [[1, 2, 3], [2, 3, 4], [3, 4, 5]]


        // ============================================================
        // Java 25: Scoped Values — standard
        // ============================================================
        ScopedValue.where(USER, "Alice").run(() ->
                System.out.println("25 scoped value: " + USER.get()));   // Alice

        // Nested scopes override
        ScopedValue.where(USER, "Alice").run(() -> {
            System.out.println("25 outer: " + USER.get());               // Alice
            ScopedValue.where(USER, "Bob").run(() ->
                    System.out.println("25 inner: " + USER.get()));      // Bob
            System.out.println("25 back to outer: " + USER.get());       // Alice
        });


        // ============================================================
        // Java 25: Flexible Constructor Bodies — standard
        // ============================================================
        try {
            new PositiveNumber(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("25 flexible ctor: " + e.getMessage());   // Must be positive
        }

        // Valid case
        new PositiveNumber(5);
        System.out.println("25 valid ctor: created PositiveNumber(5)");


        // ============================================================
        // Java 25: Module Import Declarations — standard
        // ============================================================
        // At the top of a file you can now write:
        //   import module java.base;
        // instead of importing java.util.List, java.util.stream.*, etc. one by one.
        // Not shown here because it would replace the individual imports above.
    }
}
       // 1. Java 22 — Unnamed variables
      // catch (NumberFormatException _) { }

      // 2. Java 24 — Stream Gatherers
      // stream.gather(Gatherers.windowFixed(3))

      // 3. Java 25 — Script-like Java
      // void main() { System.out.println("hi"); }

      // 4. Java 25 — Scoped Values (better ThreadLocal)
      // ScopedValue.where(USER, "alice").run(() -> USER.get());

     