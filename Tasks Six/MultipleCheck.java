import java.util.Scanner;

public class MultipleCheck{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the first integer:");
        int firstNumber = input.nextInt();

        System.out.print("Enter the second integer:");
        int secondNumber = input.nextInt();

        
        int tripled = firstNumber * 3;
        int doubled = secondNumber * 2;

       
        if (doubled != 0 && tripled % doubled == 0) {
            
	    System.out.println("The first number tripled (" + tripled + 
            
	                     ") is a multiple of the second number doubled (" + doubled + ").");
        } else {
            System.out.println("The first number tripled (" + tripled + 
                               ") is NOT a multiple of the second number doubled (" + doubled + ").");
        }

    }

}