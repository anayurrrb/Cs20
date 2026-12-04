/*
 
Program: AddCoins.java     Last Date of this Revision: October November 3rd, 2026

Purpose: Create an application that prompts the user for the number of pennies, nickels, dimes, and quarters, and then displays their total dollar amount

*/

package Mastery;

import java.util.Scanner;

//DigitExtractor asks for an integer, lets the user pick which digit to see, and repeats until they quit
public class DigitExtractor {
 public static void main(String[] args) {
     Scanner input = new Scanner(System.in);

     // Declare variables for the user's number, raw text input, and single menu letter
     int userNum;
     String choiceStr;
     char choice;

     // Ask the user for an integer once at the start
     System.out.print("Enter an integer: ");
     userNum = input.nextInt();

     // Create a Num object using the user's number so we can call its digit methods
     Num numObj = new Num(userNum);

     // Do-while loop keeps showing the menu until the user enters q or Q
     do {
         System.out.println("show (W)hole number.");
         System.out.println("show (O)nes place number.");
         System.out.println("show (T)ens place number.");
         System.out.println("show (H)undreds place number.");
         System.out.println("(Q)uit");
         System.out.print("Enter you choice: ");

         // Read input as a String and grab the first character so both lowercase and uppercase work
         choiceStr = input.next();
         choice = choiceStr.charAt(0);

         // Check which option the user picked and print the matching value from numObj
         if (choice == 'w' || choice == 'W') {
             System.out.println("The whole number is: " + numObj.getWholeNumber());
         } else if (choice == 'o' || choice == 'O') {
             System.out.println("The ones place digit is: " + numObj.getOnesDigit());
         } else if (choice == 't' || choice == 'T') {
             System.out.println("The tens place digit is: " + numObj.getTensDigit());
         } else if (choice == 'h' || choice == 'H') {
             System.out.println("The hundreds place digit is: " + numObj.getHundredsDigit());
         } else if (choice != 'q' && choice != 'Q') {
             // Tell the user if they typed a letter that isn't on the menu
             System.out.println("Invalid choice.");
         }
     } while (choice != 'q' && choice != 'Q');

 }
}



/*Screen Dump

--- Test Case 1 --- 
Enter an integer: 123
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: t
The tens place digit is: 2
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: q

--- Test Case 2--- 
Enter an integer: 158
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: w
The whole number is: 158
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: q


--- Test Case 3--- 
Enter an integer: 479
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: o
The ones place digit is: 9
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: q

*/

