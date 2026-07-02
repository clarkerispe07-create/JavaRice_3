


public class ArrayBasics{
    public static void main(String[] args){
        String[] students = {"ALice", "Bob", "Charlie", "Diana", "Eve"};

        for(int i=0; i<students.length; i++){
            System.out.println(students[i]);
        }

         System.out.println("Number of students: " + students.length);

         System.out.println();

        int[] grades = {85, 90, 78, 92, 88};
        System.out.println("Grade at index 2: " + grades[2]);

       

        grades[2] = 80;

        System.out.print("Upgraded grade: ");

        for(int i=0; i<grades.length;i++){
            System.out.print(grades[i] + " ");
        }
        
    }
}