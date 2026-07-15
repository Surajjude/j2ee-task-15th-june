package com.suraj.controller;

import java.util.List;
import java.util.Scanner;

import com.suraj.entity.Student;
import com.suraj.service.Service;

public class Controller {
	public static void main(String[] args) {

		Service service = new Service();

		Scanner sc = new Scanner(System.in);
		boolean pass = true;
		while(pass) {
			
			System.out.println("\n\nEnter 1.Display All Data   2.Insert Data   3.Update Data  4.Delete Data   5.End Program");
			int choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				service.getStudents().forEach(item -> System.out.println(item));
				break;
				
			case 2:
				System.out.println("Enter Roll: ");
				int rollNo = Integer.parseInt(sc.nextLine());
				
				System.out.println("Enter Name: ");
				String name = sc.nextLine();
				
				System.out.println("Enter email: ");
				String email = sc.nextLine();
				
				System.out.println("Enter Marks: ");
				int marks = Integer.parseInt(sc.nextLine());
				
				Student s1 = new Student(rollNo, name, email, marks);
				
				boolean ack = service.addStudent(s1);
				if (ack) {
					System.out.println("Data inserted successfully");
				} else {
					System.out.println("Something went wrong");
				}
				break;
				
			case 3:
				service.getStudents().forEach(item -> System.out.println(item));
				System.out.println("Which Student do you want to update by roll no? ");
				int sId = Integer.parseInt(sc.nextLine());
				
				System.out.println("What do you want to update? 1. Roll NO  2. Name   3. Email   4. Marks");
				int input = Integer.parseInt(sc.nextLine());
				switch (input) {
				case 1:
					System.out.println("Enter new Roll No....");
					int rollNo1 = Integer.parseInt(sc.nextLine());
					String dataType = "rollno";
					if (service.updateStudent(sId, dataType, rollNo1)) {
						System.out.println("Data updated successfully");
					} else {
						System.out.println("Something went wrong");
					}
					break;
					
				case 2:
					System.out.println("Enter new Name....");
					String name1 = sc.nextLine();
					dataType = "name";
					if (service.updateStudent(sId, dataType, name1)) {
						System.out.println("Data updated successfully");
					} else {
						System.out.println("Something went wrong");
					}
					break;
					
				case 3:
					System.out.println("Enter new Email....");
					String email1 = sc.nextLine();
					dataType = "email";
					if (service.updateStudent(sId, dataType, email1)) {
						System.out.println("Data updated successfully");
					} else {
						System.out.println("Something went wrong");
					}
					break;
					
				case 4:
					System.out.println("Enter new Marks....");
					int marks1 = Integer.parseInt(sc.nextLine());
					dataType = "marks";
					if (service.updateStudent(sId, dataType, marks1)) {
						System.out.println("Data updated successfully");
					} else {
						System.out.println("Something went wrong");
					}
					break;
					
				default:
					System.out.println("Select valid field to update.....");
					break;
				}
				break;
				
			case 4:
				service.getStudents().forEach(item -> System.out.println(item));
				System.out.println("Select Student by Roll Number to delete");
				rollNo = Integer.parseInt(sc.nextLine());
				if (service.deleteStudent(rollNo)) {
					System.out.println("Data deleted successfully");
				} else {
					System.out.println("Something went wrong");
				}
				break;
				
			case 5:
				pass=false;
				break;
				
			default:   
				System.out.println("Enter valid choice....");  
			}
			
		}

	}
}
