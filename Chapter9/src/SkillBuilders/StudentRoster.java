package SkillBuilders;

import java.util.Scanner;

public class StudentRoster {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	 
      Scanner input = new Scanner(System.in);

	 
	 System.out.print("Enter the number of students in the class: ");
	 int numStudents = input.nextInt();
	
	input.nextLine();

  
	String[] students = new String[numStudents];

	
	 for (int i = 0; i < students.length; i++) {
	 System.out.print("Enter student " + (i + 1) + "'s name: ");
	 students[i] = input.nextLine();
		        }

	
		System.out.println("Student Roster");
		
	for (String name : students) {
		            System.out.println(name);
		        }

		    }
	

	}

