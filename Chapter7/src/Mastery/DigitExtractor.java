/*
 
Program: DigitExtractor.java     Last Date of this Revision: November 30th, 2026

Purpose: Create an application that prompts the user for an integer and then displays the ones, tens, and hundreds digit of the number
*/

package Mastery;

import java.util.Scanner;


public class DigitExtractor {
 public static void main(String[] args) {
     Scanner input = new Scanner(System.in);

     
     int userNum;
     String choiceStr;
     char choice;

     
     System.out.print("Enter an integer: ");
     userNum = input.nextInt();

    
     Num numObj = new Num(userNum);

     
     do {
         System.out.println("show (W)hole number.");
         System.out.println("show (O)nes place number.");
         System.out.println("show (T)ens place number.");
         System.out.println("show (H)undreds place number.");
         System.out.println("(Q)uit");
         System.out.print("Enter you choice: ");

        
         choiceStr = input.next();
         choice = choiceStr.charAt(0);

        
         if (choice == 'w' || choice == 'W') {
             System.out.println("The whole number is: " + numObj.getWholeNumber());
         } else if (choice == 'o' || choice == 'O') {
             System.out.println("The ones place digit is: " + numObj.getOnesDigit());
         } else if (choice == 't' || choice == 'T') {
             System.out.println("The tens place digit is: " + numObj.getTensDigit());
         } else if (choice == 'h' || choice == 'H') {
             System.out.println("The hundreds place digit is: " + numObj.getHundredsDigit());
         } else if (choice != 'q' && choice != 'Q') {
             
             System.out.println("Invalid choice.");
         }
     } while (choice != 'q' && choice != 'Q');

 }
}



/*Screen Dump

--- Test Case 1 --- 
Enter an integer: 67
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: W
The whole number is: 67
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: q

--- Test Case 2--- 

Enter an integer: 12893
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: H
The hundreds place digit is: 8
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: q


--- Test Case 3--- 

Enter an integer: 6
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: w
The whole number is: 6
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter you choice: q

*/

