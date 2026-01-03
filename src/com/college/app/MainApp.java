package com.college.app;
import java.util.Scanner;
import com.college.Student;
//import com.college.Course;
import com.college.service.StudentService;
public class MainApp {

	public static void main(String[] args) {
			    Scanner sc = new Scanner(System.in);
	
   while(true) {
		        System.out.print("Enter Student Name: ");
		        String name = sc.nextLine();

		        System.out.print("Enter Age: ");
		        int age = sc.nextInt();
		        sc.nextLine();

		        System.out.print("Enter Contact Number: ");
		        String contact = sc.nextLine();

		        System.out.print("Enter Student Id: ");
		        String studentId = sc.nextLine();

		        System.out.print("Enter Department: ");
		        String department = sc.nextLine();

		        System.out.print("Enter Course Name: ");
		        String courseName = sc.nextLine();

		        System.out.print("Enter Course Fee: ");
		        double fee =sc.nextDouble();

		        Student student = new Student(studentId, department, courseName);
		        student.setName(name);
		        student.setAge(age);
		        student.setContactNumber(contact);

		        StudentService service = new StudentService();

		        double finalFee = service.calculateDiscountedFee(fee,department);
		        double discount = fee - finalFee;

		        System.out.println("\n- Student Details ");
		        student.displayStudentDetails();
		        System.out.println("Actual Fee: " + fee);
		        System.out.println("Discount : " + discount);
		        System.out.println("Final Fee: " + finalFee);
   
		       sc.close();
		    }


	}

