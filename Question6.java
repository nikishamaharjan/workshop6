
/**
 * Write a description of class Question6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question6
{
    
    public static void main(String[] args) {

        // Create a 2x2 array for 2 students and 2 subjects
        int[][] marks = new int [2][2];
        

        
        
        marks[0][0] = 80;  // Student 1, Nepali
        marks[0][1] = 75;  // Student 1, math
        marks[1][0] = 90;  // Student 2, Nepali
        marks[1][1] = 85;  // Student 2, math
        
        // Print the table header
        System.out.println("Student Marks Table");
        System.out.println("-----------------------------------");
        System.out.println("Student|Nepali|English|Total");
        System.out.println("-----------------------------------");
        
        // Print marks for each student and calculate total
        for (int i = 0; i < marks.length; i++) {
            int total = 0;
            System.out.print((i + 1) + "\t");
            
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + "\t");
                total += marks[i][j];
            }
            
            System.out.println(total);
        }
        
        System.out.println("-----------------------------------");

        
        
}

}
