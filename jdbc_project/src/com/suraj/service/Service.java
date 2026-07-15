package com.suraj.service;

import java.util.List;

import com.suraj.dao.Dao;
import com.suraj.entity.Student;

public class Service {
	private Dao dao= new Dao();
	
	public List<Student> getStudents() {	
		return dao.getStudents();
	}

	public boolean addStudent(Student s1) {
		if(s1.getRollNo()<0 || s1.getMarks()<0) {
			System.out.println("Something went wrong....");
			return false;
		}else {
			return dao.addStudent(s1);
		}
		
	}

	public boolean updateStudent(int sId,String dataType, String field) {
		if(sId<0) {
			System.out.println("Enter valid data");
			return false;
		}else {
			return dao.updateStudent(sId,dataType,field);
		}
	}
	
	public boolean updateStudent(int sId,String dataType, int field) {
		if(sId<0 || field< 0) {
			System.out.println("Enter valid data");
			return false;
		}else {
			return dao.updateStudent(sId,dataType, field);
		}
	}

	public boolean deleteStudent(int rollNo) {
		if(rollNo<0) {
			System.out.println("Enter valid data");
			return false;
		}else {
			return dao.deleteStudent(rollNo);
		}
	}

}

