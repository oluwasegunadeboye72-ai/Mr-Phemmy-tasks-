import java.util.Scanner;
public class WorldPopulationProjection{
    public static void main(String[] args){
        
	Scanner input = new Scanner(System.in);

        System.out.print("Enter current world population (e.g. 8252544632): ");
        long population = input.nextLong();

        System.out.print("Enter annual growth rate (percentage, e.g. enter 0.84 for 0.84%): ");
        double growthRatePercent = input.nextDouble();

        double growthRate = growthRatePercent / 100.0;

        System.out.println("\nEstimated world population after:");
        
	for (int year = 1; year <= 5; year++) {
            
	     population = (long) (population * (1 + growthRate));
             
	     System.out.println(year + " year" + (year > 1 ? "s" : "") + ": " + population);
        }

    }

}