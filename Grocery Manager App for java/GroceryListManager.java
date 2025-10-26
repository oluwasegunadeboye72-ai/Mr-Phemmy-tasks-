import java.util.ArrayList;
import java.util.Scanner;

public class GroceryListManager{
    
    private static ArrayList<String> groceryList = new ArrayList<>();
    
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        
	boolean running = true;
        
        while (running){
            System.out.println("\nGrocery List Manager");
            
	    System.out.println("1. Add Item");
            
	    System.out.println("2. Remove Item");
            
	    System.out.println("3. Show All Items");
            
	    System.out.println("4. Exit");
            
	    System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            
	    scanner.nextLine();  

            switch (choice){
                
		case 1:
                    addItem();
                    
                case 2:
                    removeItem();
                    
                case 3:
                    showItems();
                    break;
                case 4:
                    running = false;
                    
		    System.out.println("Exiting Grocery List Manager.");
                    
                default:
                    
		    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addItem(){
        
	System.out.print("Enter item to add: ");
        
	String item = scanner.nextLine();
        
	groceryList.add(item);
        
	System.out.println(item + " added to the list.");
    }

    private static void removeItem(){
        
	System.out.print("Enter item to remove: ");
        
	String item = scanner.nextLine();
        
	if (groceryList.remove(item)){
            
	    System.out.println(item + " removed from the list.");
        
	} else{
            
	    System.out.println(item + " not found in the list.");
        }
    }

    private static void showItems(){
        
	System.out.println("\nGrocery List:");
        
	if (groceryList.isEmpty()){
            
	    System.out.println("No items in the list.");
        
	} else {
            
	    for (String item : groceryList){
                
		System.out.println("- " + item);
            }
        }
    }
}