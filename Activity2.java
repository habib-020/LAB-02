import java.util.Scanner;
public class Activity2{
	public static void main (String[] args){


	Scanner console= new Scanner (System.in);
	int feet;
	int inches;
	System.out.print("Enter Two integer separated by spaces : ");
	
	feet = console.nextInt();
	inches = console.nextInt();


	System.out.println("Feet = " + feet);
	System.out.println("Inchs = " + inches);
	
	}
}