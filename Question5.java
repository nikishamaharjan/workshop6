import java.util.Scanner;

/**
 * Write a description of class Question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question5
{
    public static void main ( String [] args){
        String [] names={"Morang","Kathmandu","Kaski","Sindhuli"};
        
        for(int i=0;i<names.length;i++)
        {
            System.out.println(names[i]);
        }
        
        
         Scanner scan= new Scanner(System.in);
        System.out.print("How many districts do you want to enter? ");
        int numDistricts = scan.nextInt();
        scan.nextLine(); // Consume the newline character

        String[] updatedDistricts = new String[numDistricts];
        for (int i = 0; i < numDistricts; i++) {
            System.out.print("Enter district name " + (i + 1) + ": ");
            updatedDistricts[i] = scan.nextLine();
        }
        
        System.out.println("Updated list of districts:");
        for (int i = 0; i < updatedDistricts.length; i++) {
            System.out.println((i + 1) + ". " + updatedDistricts[i]);
        }
   
   
    }
}