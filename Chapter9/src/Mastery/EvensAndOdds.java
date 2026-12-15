/*
 
Program: EvensAndOdds.java     Last Date of this Revision: December 15th, 2026

Purpose: Create an application that generates 25 random integers between 0 and 99 and then displays all the evens on one line and all the odds on the next
*/

package Mastery;

public class EvensAndOdds {

private static final int NUM_VALUES = 25;
public static void main(String[] args) {
	
	// Array holds all 25 numbers so can loop through them twice without regenerating
	        int[] numbers = new int[NUM_VALUES];

	// Use a standard for loop because you need index i to put each random value in the array
	        for (int i = 0; i < numbers.length; i++) {
	        // Multiply by 100 and cast to int so the range is 0 through 99 inclusive
	        numbers[i] = (int) (100 * Math.random());
	        }

	// Print odds on the first line and evens on the second line using a helper method
	        System.out.println("ODD:");
	        printByParity(numbers, true);

	        System.out.println("EVEN:");
	        printByParity(numbers, false);
	    }

	// Helper method avoids writing the same loop twice and keeps main easy to read
	    private static void printByParity(int[] numbers, boolean wantOdd) {
	    	
	// For-each loop works here since only reading values and don't need the index
	        for (int num : numbers) {
	        boolean isOdd = (num % 2 != 0);
	        if (isOdd == wantOdd) {
	        System.out.print(num + " ");
	            }
	        }
	// Move to a new line after finishing the row of numbers
	    System.out.println();
	    }
	}


/*Screen Dump

--- Test Case 1 --- 
ODD:
23 1 9 11 79 65 21 17 95 1 85 89 47 9 
EVEN:
90 68 10 10 40 14 34 50 98 48 60 

--- Test Case 2--- 
ODD:
51 63 3 51 11 75 77 1 91 59 
EVEN:
24 16 26 98 70 12 48 22 94 28 92 68 4 86 2 

--- Test Case 3--- 
ODD:
9 1 39 45 71 29 27 53 71 85 
EVEN:
88 18 38 90 74 98 10 44 72 22 44 46 10 2 82 

*/
