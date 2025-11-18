import java.util.Scanner ;

public class Task3{	
	public static void main(String [] args){
	
	Scanner console = new Scanner (System.in);
	int SECRET = 11 ;
	double RATE  =12.50 ;

	int numb1 ;
	int numb2 ;
	int newNumb;
	

	String name;
	double hoursWorked;
	double wages ;

	
	System.out.print("Enter Integer 1 : ");
	numb1 = console.nextInt();

	System.out.print("Enter Integer 2 : " ) ;
	numb2 = console.nextInt();

	System.out.println("The Value of Number 1 is: " + numb1 +  " and value of numb2 is : " + numb2 );

	newNumb= (numb1 * 2) + numb2 ;
	System.out.println("The Value of New Number is : " + newNumb );


	newNumb = newNumb + SECRET ;
	System.out.println("New Value of newNumb is :" + newNumb );

	System.out.print("Enter Last Name : ");
	name = console.next();

	System.out.println("Enter decimal number between 0 and 70 " );
	hoursWorked = console.nextFloat();

	wages = hoursWorked * RATE ;
	

	System.out.println("Name : " + name );
	System.out.println("Pay Rate : $ " + RATE);

	System.out.println("Hours Worked : " + hoursWorked );
	System.out.println("Salary : " + wages);
	}
}