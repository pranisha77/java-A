import java.util.Scanner;

/**
 * Write a description of class lab02 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class lab02
{
    public static void main (String[] args){
        Scanner age= new Scanner(System.in);
        System.out.println("Enter first Number:");// String,double,boolean
        int firstNum=age.nextInt();
        System.out.println(firstNum);
        //Ternery Operator
    
    //()-->conditional
    String isValid= (firstNum >=18)? "Driving is allowed" : "Driving is not allowed";
    System.out.println(isValid);
    
    
    
        
        
    }
    
}