import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class Java8 {
    public static void main(String[] args) {
        
        System.out.println("Java 8 Features !");

        // Java 8 (released March 2014) was the biggest change to Java ever. It introduced functional programming to the language. 

        
        // 1. Lambda Expression
        Runnable a = () -> System.out.println("Hello, I m Lambda Expression");
        System.out.println(a);

        List<String> names = Arrays.asList("Apple", "Mango", "Oranges", "Banana", "PineApple");
        names.forEach(x -> System.out.println(x));

        // 2. Method Reference 
        names.forEach(System.out::println);  // Print using method refernce 

        List<String> upperNames = names.stream().map(String::toUpperCase).toList(); // Transform Using method reference 
        System.out.println(upperNames);

        // 3. Functional Interface - Interface with One Abstract Method
        // @FunctionalInterface 
        // interface Animal {
        //     abstract void sound();
        // }


        // 4. Stream APIs :  Process collections in a declarative, functional way. Chains of operations:

        // Find Distinct Ages 
        List<Integer> ages = List.of(61, 45, 78, 61, 33, 52, 74);

        List<Integer> maxValue = ages.stream().distinct().toList();
        maxValue.forEach(System.out::print);
        System.out.println();

        // Find Even Numbers 
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        nums.stream().filter(n -> n % 2 == 0).forEach(System.out::print);


        // 5. Interface - default and static methods introduced 

        // interface Vehicle {
        // void start();                              // abstract

        // default void honk() {                      // default method
        // System.out.println("Beep beep");
        // }

        // static Vehicle create() {                  // static method
        // return () -> System.out.println("started");
        // }
        // }


        // 6. Static Method in Interfaces - Utility methods that belong to the interface, not to instances.


        // 7. Optional Class: A container that may or may not hold a value. Replaces null for "may be absent" returns.


        // 8.  New Date and Time API (java.time): Replaced the broken Date/Calendar with immutable, thread-safe classes.

        LocalDate today = LocalDate.now();
        System.out.println(today);                              // 2026-11-22

        LocalDate birthday = LocalDate.of(1990, 5, 15);
        System.out.println(birthday);                           // 1990-05-15

        LocalTime now = LocalTime.now();
        System.out.println(now);                                // 14:30:45.123

        LocalDateTime dt = LocalDateTime.of(2026, 11, 22, 14, 30);
        System.out.println(dt);   

        // 9. forEach() on Collections: A simple way to iterate using a lambda.

        List<String> name = Arrays.asList("Alice", "Bob", "Charlie");
        name.forEach(System.out::println);

        // 10. RemoveIf and ReplaceAll

        List<Integer> marks = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        marks.removeIf(n -> n % 2 ==0); // remove based on conditions 

        marks.replaceAll(x -> x * 2);  // replace ,transform that characters ....

        System.out.println(marks);


        // 11. String.join() and String.chars()

        // String.join — clean concatenation with separator
        String joined = String.join(", ", "Alice", "Bob", "Charlie");
        System.out.println(joined);    // Alice, Bob, Charlie

        List<String> list = Arrays.asList("a", "b", "c");
        System.out.println(String.join("-", list));    // a-b-c

        // String.chars — stream of characters
        "hello".chars()
         .forEach(c -> System.out.print((char) c + " ")); // h e l l o

         
         // 12. OptionalInt, OptionalLong, OptionalDouble - Primitive versions of Optional — avoid boxing.

         OptionalInt max = IntStream.of(3, 1, 4, 1, 5).max();
         System.out.println(max.orElse(0));    // 5









    }
}

        // Java 8 Features Lists !

// 1. Lambda Expression - Anonymous Function .map(x -> x * 2);
// 2. Method Reference - .stream().map(String::toUpperCase).toList();
// 3. Functional Interface - An interface with exactly one abstract method. Lambdas implement these.
// 4. Default Method in Interface - Method with body in interface, can be overridden.
// 5. Static Method in Interface - Utility method in interface, called by InterfaceName.method();
// 6. Stream API - Process collections in functional style .filter().map().collect();
// 7. Optional - Wrapper to avoid NullPointerException, Optional.ofNullable(value);
// 8. java.time API - New Date/Time API, LocalDate.now(), LocalTime.now(), LocalDateTime.now();
// 9. java.util.function Package - Built-in functional interfaces like Predicate, Function, Consumer, Supplier.
// 10. forEach() - Loop over collections, list.forEach(x -> System.out.println(x));
// 11. removeIf(), replaceAll() - Remove or replace elements based on condition.
// 12. Collectors - Collect stream results, groupingBy, joining, toList, toMap.
// 13. String.join() - Join strings with delimiter, String.join(",", "a", "b");
// 14. Base64 - Encode / Decode Base64, Base64.getEncoder().encodeToString(bytes);
// 15. Arrays.parallelSort() - Faster sorting using multiple threads.
// 16. CompletableFuture - Async programming, CompletableFuture.supplyAsync(() -> task);
// 17. HashMap Treeification + compute* - HashMap converts to tree after 8 collisions, computeIfAbsent(), computeIfPresent().
// 18. LongAdder, StampedLock - Faster counters and locks for multithreading.
// 19. Nashorn - JavaScript engine in Java (deprecated later).
// 20. Unsigned Integer Arithmetic - Handle unsigned ints, Integer.parseUnsignedInt("4294967295");
// 21. Type Annotations - Annotations on types, List<@NonNull String> list;
// 22. Repeated Annotations - Same annotation multiple times on one element.
// 23. Parameter Names (-parameters) - Get real parameter names via reflection.
// 24. OptionalInt / Long / Double - Optional for primitives, no boxing, OptionalInt.of(10);

        
// Diamond conflict — must override
interface A { default void hi() { System.out.println("A"); } }
interface B { default void hi() { System.out.println("B"); } }

class C implements A, B {
    @Override public void hi() {
        A.super.hi();     // explicitly pick one
    }
}

// Before Java 8:  OOP + verbose anonymous classes
// After Java 8:   OOP + functional programming
//                 (lambdas, streams, Optional)