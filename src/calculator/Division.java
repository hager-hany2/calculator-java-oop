package calculator;

import java.util.Scanner;

public class Division {
    void division(Scanner scanner){
        System.out.println("=============================");
        System.out.println("Subtraction");
        System.out.println("=============================");
        Number number=new Number();
        number.num(scanner);
    	Double Total=number.num1/number.num2;
    	System.out.println("Total is :"+Total);
    }
}
