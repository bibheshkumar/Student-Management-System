package com.studentcrm.model;

import java.sql.ResultSet;

public interface DBService {
	public void connectDB();
    public boolean verifyLogin(String email, String password);
    public void saveRegistration(String name, String email,String mob);
    public ResultSet getStudents();
	public void deleteRegistration(String email);
	public void updateRegistration(String email, String mob);
    }
