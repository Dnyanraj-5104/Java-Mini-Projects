package studentmanagement;

import java.util.Scanner;

public class MainMethod {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice=0;
		StudentCollection c=new StudentCollection();
		System.out.println("Welcome to Student Management System");
		do {
			System.out.println("1.Add a new Student\n2.Remove a Student\n3.Update Student information\n4.View all Students\n5.Exit Console");
			System.out.println("Enter choice : ");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				c.addStudent();
				break;
			case 2:
				c.removeStudent();
				break;
			case 3:
				c.updateStudent();
				break;
			case 4:
				c.display();
				break;
			case 5:
				System.out.println("Exiting Console...");
				break;
			default:
				System.out.println("Invalid choice!!!");
			}
		}while(choice !=5);
	}
}
