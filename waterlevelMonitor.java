import java.util.Scanner;

/**
 * Write a description of class waterlevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class waterlevelMonitor
{ 
    public static void main(String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the water level");
        int level= sc.nextInt();
        String isValid= (level>=1000)?"Warning: Water level has reached 1000 or more!": "Status normal";
        System.out.println(isValid);
        
        
        
        
    }
}