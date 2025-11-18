/* public class Activity22 {

Scanner console = new Scanner (System.in);
import java.util.* ;
{
public static void main (String [] args )
int width;
System.out.print("Enter lenght of rectangle : " );
width=console.nextInt()
System.out.println();
int lenght;
System.out.print("Enter width of rectangle :" );
lenght = console.nextInt();
System.out.println();
area = lenght * width ;
System.out.println(" Area = " + area );
System.out.println("Perimeter = + perimeter);
perimeter = 2 * (lenght + width );
int area;
int perimeter;
} }
*/



import java.util.*;
public class Task2{
	public static void main (String [] args ) {
	Scanner console = new Scanner (System.in);

	int lenght;
	int width;
	int area ;
	int perimeter;

	System.out.print(" Enter lenght of rectangle : " );
	lenght = console.nextInt();
	

	System.out.print("Enter Width of rectamgle : " ) ;
	width = console.nextInt();

	area = lenght * width ;
	perimeter = 2 * (lenght * width );

	
	System.out.println("Area = " + area );
	System.out.println("Perimeter = " + perimeter );
	}
}
  