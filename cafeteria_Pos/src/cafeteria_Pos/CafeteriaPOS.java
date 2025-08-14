package cafeteria_Pos;

import java.util.Scanner;
import java.util.InputMismatchException;

public class CafeteriaPOS {
	public static void main(String [] args) {
		
		Scanner keyboard = new Scanner(System.in);
		double total = 0.0;
		int choice;
		String itemName;
		double price = 0.0;
		int qty;
		
		while (true) {
			printMenu();
			try {
				System.out.println("Please enter your choice : ");
				choice = keyboard.nextInt();
				System.out.println();
				
				
				if (choice == 9) { 
		            System.out.printf("Final bill: $%.2f\n\n",total);
		    		keyboard.close();
		            break;
				}else {
				switch (choice) {
				case 1:itemName = "Pizza";price = 8.99;break;
	            case 2:itemName = "Burger";price = 5.99;break;
	            case 3:itemName = "Pasta";price = 6.49;break;
	            case 4:itemName = "Salad Bowl";price = 7.49;break;
	            case 5:itemName = "Veggie Wrap";price = 9.99;break;
	            case 6:itemName = "Vegetable Samosa";price = 4.49;break;
	            case 7:itemName = "Vegetable Biryani";price = 10.99;break;
	            case 8:itemName = "Indian Thali";price = 9.99;break;
	            default:System.out.println("Invalid choice, try again.");continue;
				}
				System.out.println("Quantity : ");
				qty = keyboard.nextInt();
				price = price*qty;
				total += price;
				System.out.printf("Added %s: $%.2f | Running total: $%.2f%n%n", itemName, price, total);
				}
			}catch (InputMismatchException e ){
				System.out.println("Invalid input !!! please provid a valid input\n");
				keyboard.nextLine();
				System.out.println();
			}
		}
	}
	public static void printMenu() {
		System.out.println("              Menu             ");
		System.out.println(" 1. Pizza              -   8.99");
		System.out.println(" 2. Burger             -   5.99");
		System.out.println(" 3. Pasta              -   6.49");
		System.out.println(" 4. Salad Bowl         -   7.49");
		System.out.println(" 5. Veggie Wrap        -   9.99");
		System.out.println(" 6. Vegetable Samosa   -   4.49");
		System.out.println(" 7. Vegetable Biryani  -  10.99");
		System.out.println(" 8. Indian Thali       -   9.99");
		System.out.println(" 9.            Exit        \n\n");
	}
}
