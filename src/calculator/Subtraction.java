package calculator;

import java.util.Scanner;
	public class Subtraction {
		Scanner scanner =new Scanner(System.in);
	    void subtraction(Scanner scanner){
	        System.out.println("=============================");
	        System.out.println("Subtraction");
	        System.out.println("=============================");
	        Number number=new Number();
	        number.num(scanner);
	    	Double Total=number.num1-number.num2;
	    	System.out.println("Total is :"+Total);
	    }
}
