import java.util.Scanner;

public class BMICalculator{
    public static void main(String[] args){
        
	Scanner input = new Scanner(System.in);

        
        
	System.out.print("Enter your weight in pounds: ");
        
	int weightInPounds = input.nextInt();

        System.out.print("Enter your height in inches: ");
        
	int heightInInches = input.nextInt();

        
        int bmi = (weightInPounds * 703) / (heightInInches * heightInInches);

        
        System.out.println("\nYour BMI is: " + bmi);

        
        System.out.println("\nBMI Categories (NHLBI):");
        
	System.out.println("Underweight: less than 18");
        
	System.out.println("Normal weight: 18–24");
        
	System.out.println("Overweight: 25–29");
        
	System.out.println("Obese: 30 or more");

        
        if (bmi < 18) {
        
	    System.out.println("You are underweight.");
        
	} else if (bmi <= 24) {
        
	    System.out.println("You have a normal weight.");
        
	} else if (bmi <= 29) {
        
	    System.out.println("You are overweight.");
        
	} else {
        
	    System.out.println("You are obese.");
        }
    }
}