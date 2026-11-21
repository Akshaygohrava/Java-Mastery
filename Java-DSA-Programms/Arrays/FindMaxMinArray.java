import java.util.Collections;
import java.util.ArrayList;
import java.util.LinkedList;
public class FindMaxMinArray {
    public static void main(String args[]) {

        System.out.println("Arrays Programms !");
        System.out.println("Find Min & Max From Arrays");

        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(54);
        marks.add(44);
        marks.add(67);
        marks.add(76);
        marks.add(66);
        marks.add(2, 67);
        System.out.println(marks.get(1));

        System.out.println(marks);
        
        Collections.sort(marks);
        System.out.println("Sorted Marks: " + marks); //Sort an Integer Array

        Collections.sort(marks, Collections.reverseOrder()); //Sort In Reverse
        System.out.println("Reverse Sorted: " + marks);

        System.out.println("Min Marks: " + Collections.min(marks)); // Highest Marks 
        System.out.println("Max Marks: " + Collections.max(marks));  // Lowest Marks 



        // Find Second Highest Array 
        int[] num = {34, 54, 65, 33, 41, 67};

        ArrayList<Integer> nums = new ArrayList<>();

        for(int values : num) {
            nums.add(values);
        }

        Collections.sort(nums, Collections.reverseOrder());

        System.out.println("Second Highest Number in Array : " + nums.get(1));

        // Find High and Low Without Using COllections 

        int[] age = {45, 76, 89, 21, 22, 98, 11};

        // find max age - Highest Age  

        int max = age[0];
        int min = age[0];

        for(int i = 0; i <= age.length - 1;i++) {
            if (max < age[i]) {
                max = age[i];
            }
        }
        for(int i = 0; i <= age.length - 1;i++) {
            if (min > age[i]) {
                min = age[i];
            }
        }

        System.out.println("The Highest Age : " + max);
        System.out.println("The Smallest Age : " + min);


        
    }
}
