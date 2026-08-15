package com.cji.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
		public static Connection getConnection() {
			//Driver registration 
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			}catch(ClassNotFoundException e) {
				System.out.println("Check driver class path -"+e.getMessage());
			}
			//Initiate connection object 
			Connection connection = null;
			try {
				connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mail","root","root");
			}catch(SQLException e) {
				System.out.println("Check connection string -"+e.getMessage());
			}
			//return connection object 
			if(connection != null) {
				System.out.println("Connection is up & running");
			}else {
				System.out.println("Connection failed");
			}
			return connection;
		}
		public static void main(String [] args) {
			getConnection();
		}
		
}