import java.util.Scanner;

/**
 * Write a description of class aushadipasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class aushadipasal
{public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the medicine name");
    String name= sc.nextLine();
    System.out.println("Enter the price");
    double price= sc.nextDouble();
    System.out.println("Enter the quantity");
    int  amount= sc.nextInt();
    sc.nextLine();
    
    //System.out.println("|| Medicine || price || Quantity||");
        
     System.out.println("Enter the medicine name");
    String name2= sc.nextLine();
    System.out.println("Enter the price");
    double price2= sc.nextDouble();
    System.out.println("Enter the quantity");
    int  amount2= sc.nextInt();
    sc.nextLine();
    
    //System.out.println("|| Medicine || price || Quantity||");
    
    System.out.println("Enter the medicine name");
    String name3= sc.nextLine();
    System.out.println("Enter the price");
    double price3= sc.nextDouble();
    System.out.println("Enter the quantity");
    int  amount3= sc.nextInt();
    sc.nextLine();
    
    System.out.println("|| Medicine || price || Quantity||");
    System.out.println("|| "+name+" || "+price+"|| "+amount+"|| ");
    System.out.println("|| "+name2+" || "+price2+"|| "+amount2+"|| ");
    System.out.println("|| "+name3+" || "+price3+"|| "+amount3+"|| ");
    sc.close();}
    }