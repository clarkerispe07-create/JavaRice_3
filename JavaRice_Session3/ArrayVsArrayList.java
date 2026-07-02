import java.util.ArrayList;
import java.util.Arrays;

public class ArrayVsArrayList{
    public static void main(String[] args){

       String[] students = {"Alice", "Bob", "Charlie"};
        
            System.out.println("Promotion 27 Students: ");
            for(int i=0; i<students.length; i++){
                System.out.println(students[i] + ", ");
            }

            System.out.println();
            System.out.println();

            ArrayList<String> dailyTasks = new ArrayList<>(Arrays.asList("Attend class", "Complete assignment", "Study Java"));

            System.out.print("Daily tasks: " + dailyTasks);
            



    }
}