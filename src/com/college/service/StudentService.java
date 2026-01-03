package com.college.service;
public class StudentService {
	public double calculateDiscountedFee( double fee,String department) {
        if (department.equalsIgnoreCase("IT")) {
            return fee * 0.90;
        }else {
        	System.out.println("No Discount");
          return fee;
        }
    }
}
