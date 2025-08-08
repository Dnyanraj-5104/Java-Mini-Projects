package todolist;

import java.util.ArrayList;
import java.util.Scanner;

public class MainMethod {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice=0;
		TaskOperation op=new TaskOperation();
		System.out.println("Welcome to To Do List manager");
		do {
			System.out.println("1.Add a new Task\n2.Remove Task\n3.Mark Task as completed\n4.View Tasks\n5.Exit the console");
			System.out.println("Enter your choice : ");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				op.addTask();
				break;
			case 2:
				op.removeTask();
				break;
			case 3:
				op.markAsCompleted();
				break;
			case 4:
				op.viewTask();
				break;
			case 5:
				System.out.println("Exiting Console...");
				break;
			default:
				System.out.println("Invalid choice!!!");
			}
		}while(choice != 5);
	}
}
