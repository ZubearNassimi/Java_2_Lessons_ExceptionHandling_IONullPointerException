/**
 * @author Zubear Nassimi
 */
package ExceptionHandling;
import java.util.*;

public class IONullPointerException 
{
    public static void main(String[] args) 
    {
        try
        {
            Scanner input = new Scanner(System.in);
            String    str = null;
            
            System.out.println(str);
            System.out.println(str.toString());              
        }
        catch (NullPointerException e)
        {
            System.out.println(e.toString());
            System.out.println("An exception was thrown");
        }
        System.out.println("Last line");
    }
}

/*

ArithmeticException             a / 0
InputMismatchException          input.nextInt()
NumberFormatException           integer.valueOf()
IllegalArgumentException        integer.valueOF()
NullPointerException            null.toString()

*/
