/*
 
Program: Analysis.java     Last Date of this Revision: December 17th, 2026

Purpose: Create an application that prompts the user for numbers in the range 1 through 50, terminated by a sentinel, and then performs the following analysis on the numbers
*/

package Mastery;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Analysis {
	
//Bounds and sentinel as constants so it doesnt repeat numbers or mix up rules
private static final int MIN_VAL = 1;
private static final int MAX_VAL = 50;
private static final int SENTINEL = 99;

    public static void main(String[] args) {
       
    Scanner input = new Scanner(System.in);
    DecimalFormat oneDecimal = new DecimalFormat("0.0");

//Index 1..50 stores how many times each valid number shows up (size 51 so index == number)
        int[] counts = new int[MAX_VAL + 1];
        int totalCount = 0;
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

//Keep asking until sentinel 99 is entered so user can enter any amount of data
        while (true) {
       System.out.print("Enter a number from 1 to 50 (99 to end) : ");
       
       int entry = input.nextInt();

//Break right away so 99 isn't counted as a score or treated as out of range
            if (entry == SENTINEL) {
                break;
            }

//Only record numbers in 1..50 so invalid numbers don't crash counts[entry]
            if (entry >= MIN_VAL && entry <= MAX_VAL) {
                
                totalCount += 1;
                sum += entry;

                counts[entry] += 1;
                
                if (entry > max) {
                    max = entry;
                }
                if (entry < min) {
                    min = entry;
                }
            } else {
                System.out.println("Invalid input. Enter a number from 1 to 50, or 99 to end.");
            }
        }

//Only calculate stats if at least one valid number was entered, avoiding divide by zero
        if (totalCount > 0) {
//Cast sum to double so decimal averages like 27.5 don't get cut off by int division
         double average = (double) sum / totalCount;
        int range = max - min;
        int mostFrequent = findMostFrequent(counts);

     System.out.println("The average of the numbers entered are: " + oneDecimal.format(average));
     System.out.println("The maximum number entered is: " + max);
      System.out.println("The values have a range: " + range);
     System.out.println("The median value is: " + mostFrequent);
     System.out.println("histogram:");
            printHistogram(counts);
        } else {
            System.out.println("No valid numbers were entered.");
        }

        input.close();
    }

// Helper method finds the number that occurs most often, matching the prompt's median rule
    private static int findMostFrequent(int[] counts) {
        int bestNum = MIN_VAL;
        int highestFreq = counts[MIN_VAL];

//Start at MIN_VAL + 1 since bestNum already starts with index MIN_VAL's count
        for (int i = MIN_VAL + 1; i <= MAX_VAL; i++) {
            if (counts[i] > highestFreq) {
        highestFreq = counts[i];
        bestNum = i;
            }
        }
        return bestNum;
    }

//Helper method prints the 10 five-unit ranges (1-5 up to 46-50) to keep main clean and readable
    private static void printHistogram(int[] counts) {
        for (int bucket = 0; bucket < 10; bucket++) {
//Offset math shifts bucket 0..9 into 1..46 as the start of each 5-number group
     int low = MIN_VAL + (bucket * 5);
    int high = low + 4;

      int bucketTotal = 0;
//Add up all frequencies inside this 5-number range
     for (int num = low; num <= high; num++) {
      bucketTotal += counts[num];
            }

  //Pad single digit numbers so the colon and stars line up in a neat way
            System.out.printf("%2d - %2d : ", low, high);
            for (int star = 0; star < bucketTotal; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

/*Screen Dump

--- Test Case 1 --- textbook example

Enter a number from 1 to 50 (99 to end) : 46
Enter a number from 1 to 50 (99 to end) : 48
Enter a number from 1 to 50 (99 to end) : 8
Enter a number from 1 to 50 (99 to end) : 7
Enter a number from 1 to 50 (99 to end) : 28
Enter a number from 1 to 50 (99 to end) : 28
Enter a number from 1 to 50 (99 to end) : 99
The average of the numbers entered are: 27.5
The maximum number entered is: 48
The values have a range: 41
The median value is: 28
histogram:
 1 -  5 : 
 6 - 10 : **
11 - 15 : 
16 - 20 : 
21 - 25 : 
26 - 30 : **
31 - 35 : 
36 - 40 : 
41 - 45 : 
46 - 50 : **


--- Test Case 2--- small numbers

Enter a number from 1 to 50 (99 to end) : 12
Enter a number from 1 to 50 (99 to end) : 4
Enter a number from 1 to 50 (99 to end) : 6
Enter a number from 1 to 50 (99 to end) : 3
Enter a number from 1 to 50 (99 to end) : 99
The average of the numbers entered are: 6.2
The maximum number entered is: 12
The values have a range: 9
The median value is: 3
histogram:
 1 -  5 : **
 6 - 10 : *
11 - 15 : *
16 - 20 : 
21 - 25 : 
26 - 30 : 
31 - 35 : 
36 - 40 : 
41 - 45 : 
46 - 50 : 

--- Test Case 3--- big numbers

Enter a number from 1 to 50 (99 to end) : 50
Enter a number from 1 to 50 (99 to end) : 49
Enter a number from 1 to 50 (99 to end) : 34
Enter a number from 1 to 50 (99 to end) : 27
Enter a number from 1 to 50 (99 to end) : 50
Enter a number from 1 to 50 (99 to end) : 99
The average of the numbers entered are: 42.0
The maximum number entered is: 50
The values have a range: 23
The median value is: 50
histogram:
 1 -  5 : 
 6 - 10 : 
11 - 15 : 
16 - 20 : 
21 - 25 : 
26 - 30 : *
31 - 35 : *
36 - 40 : 
41 - 45 : 
46 - 50 : ***

*/
