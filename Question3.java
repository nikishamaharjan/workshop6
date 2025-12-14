import java.util.Scanner;

/**
 * Write a description of class Question3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question3
{
    public static void main ( String [] args){
        
        String [] names = {"Saroj","Sushant","Ujjwal","Rabina","Sandesh"};
        
       /* for(int i=0; i<names.length;i++)
        {
        System.out.println(names[i]);
    }
    
    System.out.println(names[2]);
    
    names[4]="Ram";
    System.out.println(names[4]);
    */
   
   // input
   
   Scanner input= new Scanner (System.in);
   
  
   System.out.println("Pass an index for which you want to update value");
   int idx=input.nextInt();
   
   input.nextLine();
   
   System.out.println("Enter the value for index");
   String value=input.nextLine();
   
   names[idx]=value;
   
   
   
   
   

   
}
}