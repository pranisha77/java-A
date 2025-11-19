
/**
 * Write a description of class week3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class week3
{
    public static void main(String[] args){
        int age;// declare variable
        age= 18; //assign the variable
        System.out.println(age);
        int qty=8;
        //Implicit typecastinng--> Widening Casting
        int h=10;
        double k=h;
        System.out.println(k);
         byte i=9;
        short e=i;
        System.out.println(e);
        // Explicit Typecasting--> Narrowing Casting
        
       double gh=10.65;
       int df= (int)gh;
       System.out.println(df);
       double rf=4.45;
       int ws= (int)rf;
       System.out.println(ws);
       // Exceptions in arithmetic operations
       short st=10;
       short sr=9;
       short as= (short)(st+sr);
       System.out.println(as);
       // Let's check max, min and size of the values
       //for byte
       System.out.println(Byte.MAX_VALUE);
       System.out.println(Byte.MIN_VALUE);
       System.out.println(Byte.SIZE);
       System.out.println(Byte.BYTES);
       // Escape Sequence
       System.out.println("Hello\nWorld");
       System.out.println("Hamro\tNepal");
       System.out.println("He said\" Hi\"");
       System.out.print("\u2764");

       
       
       
       
       
        
        
    }
}