package com.suraj.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.suraj.entity.Student;

import utility.DBUtility;

public class Dao {
	private Statement st = null;
	
	private ResultSet rs = null;
	
	private List<Student> sList = new ArrayList<>();
	private Connection conn=null;
	private PreparedStatement ps =null;
	
	
	public List<Student> getStudents() {
		try {
			sList.clear();
			conn = DBUtility.getConnection();
			st = conn.createStatement();
			rs = st.executeQuery("select * from student");
			while(rs.next()) {
				int rollno = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				int marks = rs.getInt(4);
				
				Student s = new Student(rollno, name, email, marks);
				sList.add(s);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return sList;
	}



	public boolean addStudent(Student s1) {
		conn= DBUtility.getConnection();
		try {
			ps = conn.prepareStatement("INSERT into student values(?,?,?,?)");
			ps.setInt(1,s1.getRollNo());
			ps.setString(2, s1.getName());
			ps.setString(3, s1.getEmail());
			ps.setInt(4, s1.getMarks());
			
			int ack = ps.executeUpdate();
			if(ack>0) return true;
			else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}



	public boolean updateStudent(int sId,String dataType, String field) {
		conn = DBUtility.getConnection();
		try {
			ps = conn.prepareStatement("UPDATE student SET "+dataType+"=? WHERE rollno=?");
			ps.setString(1, field);
			ps.setInt(2, sId);
			int ack = ps.executeUpdate();
			if(ack>0) return true;
			else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean updateStudent(int sId,String dataType, int field) {
		conn = DBUtility.getConnection();
		try {
			ps = conn.prepareStatement("UPDATE student SET "+dataType+"=? WHERE rollno = ?");
			ps.setInt(1, field);
			ps.setInt(2, sId);
			int ack = ps.executeUpdate();
			if(ack>0) return true;
			else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}



	public boolean deleteStudent(int rollNo) {
		conn = DBUtility.getConnection();
		try {
			ps = conn.prepareStatement("DELETE FROM student WHERE rollno = ?");
			ps.setInt(1, rollNo);
			int ack = ps.executeUpdate();
			if(ack>0)return true;
			else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
}
