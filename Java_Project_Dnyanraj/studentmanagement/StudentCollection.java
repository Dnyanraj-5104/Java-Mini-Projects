package studentmanagement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class StudentCollection {
	
	ArrayListStudent list=new ArrayListStudent();
	Scanner sc=new Scanner(System.in);
	
	method to add student
	void addStudent() {
		System.out.println(Enter student id to add  );
		int id=sc.nextInt();
		IteratorStudent i= list.iterator();
		boolean exist=false;
		while(i.hasNext()) {
			if(i.next().getId()==id) {
				System.out.println(Student with id +id+ already exists!!!);
				System.out.println();
				exist=true;
				break;
			}
		}
		if(!exist) {
			System.out.println(Enter name of student  );
			String name=sc.next();
			System.out.println(Enter year of student  );
			int year=sc.nextInt();
			System.out.println(Enter branch of student  );
			String branch=sc.next();
			System.out.println(Enter cgpa of student  );
			float cgpa=sc.nextFloat();
			list.add(new Student(id, name, year, branch, cgpa));
			System.out.println(Student added!!!);
			System.out.println();
		}
	}
	
	method to remove student
	void removeStudent() {
		if(list.isEmpty()) {
			System.out.println(List is empty!!!);
			System.out.println();
		}
		else {
			System.out.println(Enter student id to remove  );
			int id=sc.nextInt();
			IteratorStudent i= list.iterator();
			boolean exist=false;
			while(i.hasNext()) {
				Student temp=i.next();
				if(temp.getId()==id) {
					list.remove(list.indexOf(temp));
					System.out.println(Student removed);
					System.out.println();
					exist=true;
					break;
				}
			}
			if(!exist) {
				System.out.println(No student with id +id+ exists!!!);
				System.out.println();
			}
		}
	}
	
	method to view students
	void display() {
		if(list.isEmpty()) {
			System.out.println(No student to display, list is empty!!!);
			System.out.println();
		}
		else {
			System.out.println(Student with their details are  );
			for(Student slist) {
				System.out.println(s);
			}
			System.out.println();
		}
	}
	
	method to update student data
	void updateStudent() {
		if(list.isEmpty()) {
			System.out.println(List is empty!!!);
		}
		else {
			System.out.println(Enter student id to update student  );
			int id=sc.nextInt();
			IteratorStudent i= list.iterator();
			boolean exist=false;
			while(i.hasNext()) {
				Student temp=i.next();
				if(temp.getId()==id) {
					System.out.println(Enter name  );
					String name=sc.next();
					System.out.println(Enter year  );
					int year=sc.nextInt();
					System.out.println(Enter branch  );
					String branch=sc.next();
					System.out.println(Enter cgpa  );
					float cgpa=sc.nextFloat();
					temp.setName(name);
					temp.setBranch(branch);
					temp.setCgpa(cgpa);
					temp.setYear(year);
					exist=true;
					break;
				}
			}
			if(!exist) {
				System.out.println(No student with id +id+ exists!!!);
			}
		}
		
	}
	
	

}
