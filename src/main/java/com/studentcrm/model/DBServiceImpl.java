package com.studentcrm.model;

import java.sql.*;

public class DBServiceImpl implements DBService {
	private Connection con;
	private Statement stmnt;

	@Override
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentcrm","root","7070063349bk");
			stmnt=con.createStatement();
		}
         catch(Exception e) {
        	 e.printStackTrace();
         }
	}
     @Override
     public boolean verifyLogin(String email, String password) {
		try {
			
		ResultSet result=stmnt.executeQuery("select * from login where email='"+email+"' and password='"+password+"'");
		return result.next();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}
	 public void saveRegistration(String name, String email,String mob) {
		 try {
				
				stmnt.executeUpdate("insert into registration values('"+name+"','"+email+"','"+mob+"')");
				}
				catch(Exception e) {
					e.printStackTrace();
				}
		
	 }
	 public ResultSet getStudents() {
		 try {
				
				ResultSet result=stmnt.executeQuery("select * from registration");
				return result;
				}
				catch(Exception e) {
					e.printStackTrace();
				} 
		
		return null;
	 }
	 public void deleteRegistration(String email) {
		 try {
				
				stmnt.executeUpdate("delete from registration where email='"+email+"'");
				}
				catch(Exception e) {
					e.printStackTrace();
				}
		
	 }
	 public void updateRegistration(String email, String mob) {
		 try {
				
				stmnt.executeUpdate("update registration set mob='"+mob+"' where email='"+email+"'");
				}
				catch(Exception e) {
					e.printStackTrace();
				}
		
		
	 }

}
