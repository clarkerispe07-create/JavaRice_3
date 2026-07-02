import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListBasics {
    public static void main(String[] args){
        ArrayList<String> courses = new ArrayList<>(Arrays.asList("Java", "Python", "Web Development"));

        System.out.print("Initial courses: ");
        for(int i=0;i<courses.size(); i++){
            System.out.print(courses.get(i) + ", ");
        }

        courses.remove(1);

        courses.add("Database");

        System.out.println();
        System.out.print("Updated courses: ");
        for(int i=0; i<courses.size(); i++){
            System.out.print(courses.get(i) + ", ");
        }

        System.out.println();
        System.out.println();


        ArrayList<Integer> temperatures = new ArrayList<>(Arrays.asList(25, 30, 22, 28, 35));

        System.out.println("Temperature at index 1: " + temperatures.get(1));

        temperatures.set(1, 27);

        System.out.print("Updated temoperature: ");
        for(int i=0;i<temperatures.size(); i++){
            System.out.print(temperatures.get(i) + ", ");
        }

        System.out.println();

        System.out.println("Size of the list is: " + temperatures.size());

        System.out.print("Does the list contains 35? ");
        if(temperatures.contains(35)){
            System.out.print("true");
        }else{
            System.out.print("false");
        }
    }
}
