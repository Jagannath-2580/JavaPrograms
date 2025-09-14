package com.nit.hk.Exception;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBC {

	public static void main(String[] args)throws Exception {
		
		String dburl = "jdbc:oracle:thin:@localhost:1521/ORCL";
		String username="system";
		String password="1234";
		
			Connection conn=DriverManager.getConnection(dburl,username,password);
			System.out.println("connection successful!");
		
			
	}

}
