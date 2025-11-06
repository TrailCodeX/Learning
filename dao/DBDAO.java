package com.mvc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBDAO {
	
	public static Connection dbCon;
	public static final String dbDriver="com.mysql.cj.jdbc.Driver";
	public static final String dbURL="jdbc:mysql://localhost:3306/library_manage";
	public static final String user="root";
	public static final String pass="merin";
	
	
	//create method for db connection
	
	public static void connect() throws ClassNotFoundException, SQLException{
		
		if(dbCon==null || dbCon.isClosed()) {
			Class.forName(dbDriver);
			dbCon=DriverManager.getConnection(dbURL,user,pass);
			System.out.println("DataBase Connected Successfully.........");
		}
	}

}
