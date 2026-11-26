import java.util.HashMap;

public class StudentReport {
    
    String name;
    int age;

    StudentReport(String name, int age) {
        this.name = name;
        this.age = age;
    }

    

    


    public static void main(String[] args) {

        HashMap<String, Integer> students = new HashMap<>();

        students.put("Akshay", 95);
        students.put("Deepesh", 82);
        students.put("Rahul", 36);
        students.put("Siddhesh", 91);
        students.put("Vivek", 61);
        students.put("Chandra", 79);
        students.put("Nishant", 54);
        students.put("Mandar", 71);
        students.put("Shubham", 39);

        System.out.println(students.get("Rahul"));
        
        
    }
}
