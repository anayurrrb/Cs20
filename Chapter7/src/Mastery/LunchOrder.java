/*
 
Program: LunchOrder.java     Last Date of this Revision: October November 26th 2026

Purpose: Create an application that prompts the user for  the number of hamburgers, salads, french fries, and sodas ands then displays the total for the order.
*/

package Mastery;

import java.text.NumberFormat;
import java.util.Scanner;

public class LunchOrder {
    public static void main(String[] args) {
    
        
        Scanner input = new Scanner(System.in);

       
        NumberFormat money = NumberFormat.getCurrencyInstance();

        
        Food hamburger = new Food(1.85, 9, 33, 1);
        Food salad = new Food(2.00, 1, 11, 5);
        Food fries = new Food(1.30, 11, 36, 4);
        Food soda = new Food(0.95, 0, 38, 0);

    
        int numBurgers;
        int numSalads;
        int numFries;
        int numSodas;
        double total;

       
        System.out.print("Enter number of hamburgers: ");
        numBurgers = input.nextInt();
        System.out.println("Each hamburger has " + hamburger.getFat() + "g of fat, "
                + hamburger.getCarbs() + "g of carbs, and " + hamburger.getFiber() + "g of fiber.");
        System.out.println();

       
        System.out.print("Enter number of salads: ");
        numSalads = input.nextInt();
        System.out.println("Each salad has " + salad.getFat() + "g of fat, "
                + salad.getCarbs() + "g of carbs, and " + salad.getFiber() + "g of fiber.");
        System.out.println();

        
        System.out.print("Enter number of fries: ");
        numFries = input.nextInt();
        System.out.println("French fries have " + fries.getFat() + "g of fat, "
                + fries.getCarbs() + "g of carbs, and " + fries.getFiber() + "g of fiber.");
        System.out.println();

       
        System.out.print("Enter number of sodas: ");
        numSodas = input.nextInt();
        System.out.println("Each soda has " + soda.getFat() + "g of fat, "
                + soda.getCarbs() + "g of carbs, and " + soda.getFiber() + "g of fiber.");
        System.out.println();

     
        total = (numBurgers * hamburger.getPrice())
                + (numSalads * salad.getPrice())
                + (numFries * fries.getPrice())
                + (numSodas * soda.getPrice());

       
        System.out.println("Your order comes to: " + money.format(total));
    }
}



/*Screen Dump

--- Test Case 1 --- regular amount of food (two people wise)
Enter number of hamburgers: 3
Each hamburger has 9.0g of fat, 33.0g of carbs, and 1.0g of fiber.

Enter number of salads: 4
Each salad has 1.0g of fat, 11.0g of carbs, and 5.0g of fiber.

Enter number of fries: 2
French fries have 11.0g of fat, 36.0g of carbs, and 4.0g of fiber.

Enter number of sodas: 5
Each soda has 0.0g of fat, 38.0g of carbs, and 0.0g of fiber.

Your order comes to: $20.90
Total: $0.89

--- Test Case 2--- quite a bit of food
Enter number of hamburgers: 10
Each hamburger has 9.0g of fat, 33.0g of carbs, and 1.0g of fiber.

Enter number of salads: 0
Each salad has 1.0g of fat, 11.0g of carbs, and 5.0g of fiber.

Enter number of fries: 5
French fries have 11.0g of fat, 36.0g of carbs, and 4.0g of fiber.

Enter number of sodas: 20
Each soda has 0.0g of fat, 38.0g of carbs, and 0.0g of fiber.

Your order comes to: $44.00


--- Test Case 3--- absurd amount of food.
Enter number of hamburgers: 89
Each hamburger has 9.0g of fat, 33.0g of carbs, and 1.0g of fiber.

Enter number of salads: 186
Each salad has 1.0g of fat, 11.0g of carbs, and 5.0g of fiber.

Enter number of fries: 34
French fries have 11.0g of fat, 36.0g of carbs, and 4.0g of fiber.

Enter number of sodas: 768
Each soda has 0.0g of fat, 38.0g of carbs, and 0.0g of fiber.

Your order comes to: $1,310.45


*/
