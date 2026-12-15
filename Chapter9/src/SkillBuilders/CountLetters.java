package SkillBuilders;

import java.util.Scanner;

public class CountLetters {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a phrase: ");
        String sentence = input.nextLine();
        input.close();
        
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            char current = sentence.charAt(i);
            
            if (Character.isLetter(current)) {
                count++;
            }
        }
        System.out.println("Number of letters: " + count);
    }
}
