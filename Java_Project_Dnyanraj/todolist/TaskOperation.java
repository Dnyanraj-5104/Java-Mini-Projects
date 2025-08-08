package todolist;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskOperation {
	Scanner sc=new Scanner(System.in);
	ArrayList<ToDoList> list = new ArrayList<ToDoList>();
	
	//method to add task
	void addTask() {
		System.out.println("Enter task description : ");
		String info=sc.nextLine();
		list.add(new ToDoList(info, false));
		System.out.println("Task added!!!");
		System.out.println();
	}
	
	//method to view tasks
	void viewTask() {
		if(list.isEmpty()) {
			System.out.println("No tasks added!!!");
		}
		else {
			System.out.println("Tasks are : ");
			for(int i=0;i<list.size();i++) {
				System.out.println((i+1)+" : "+list.get(i));
			}
	}
}
	
	//method to mark task as completed
	void markAsCompleted() {
		viewTask();
		System.out.println("Enter task to mark as complete : ");
		int ch=sc.nextInt();
		list.get(ch-1).markCompleted();
		System.out.println("Task marked as completed!!!");
		System.out.println();
	}
	
	//method to remove task
	void removeTask() {
		if(list.isEmpty()) {
			System.out.println("No tasks added!!!");
		}
		else {
			viewTask();
			System.out.println("Enter task to remove : ");
			int ch=sc.nextInt();
			list.remove(ch-1);
			System.out.println("Task removed!!!");
			System.out.println();
		}
	}
	
}
