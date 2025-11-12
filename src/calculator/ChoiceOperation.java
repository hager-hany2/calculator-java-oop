package calculator;

import java.util.Scanner;

public class ChoiceOperation {
    void choice() {
    	Scanner scanner=new Scanner(System.in);
        int choice;

        boolean running=true;
        while(running) {
            System.out.println("===========calc============");
            System.out.println("Choose an option:");
            System.out.println("1. +");
            System.out.println("2. -");
            System.out.println("3. *");
            System.out.println("4. /");
            System.out.println("5. Exit");
            System.out.println("=============================");
            System.out.print("Your choice: ");
            choice=scanner.nextInt();
            scanner.nextLine();
            switch(choice) {
            case 1 ->new Addition().Add(scanner);
            case 2 ->new Subtraction().subtraction(scanner);
            case 3 ->new Multiplication().multiplication(scanner);
            case 4 ->new Division().division(scanner);
            case 5->{System.out.println("Thanks for using calac");
             running = false;
            }
           default -> System.out.println("Invalid choice! Please try again.");
            }
            }
        }
    }

