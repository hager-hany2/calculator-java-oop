package calculator;

import java.util.Scanner;

public class Addition {
	Scanner scanner =new Scanner(System.in);
    void Add(Scanner scanner){
        System.out.println("=============================");
        System.out.println("Addition");
        System.out.println("=============================");
        Number number=new Number();
        number.num(scanner);
    	Double Total=number.num1+number.num2;
    	System.out.println("Total is :"+Total);
    }
}
