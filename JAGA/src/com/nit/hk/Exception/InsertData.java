package com.nit.hk.Exception;
import java.sql.*;
import java.io.*;

public class InsertData {
	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.OracleDriver");
		String jdbc_url="jdbc:oracle:thin:@localhost:1521:ORCL";
		String user="MYDB9AM";
		String pwd="ABC";
		String query="insert into student values(105,'PUSPA',9000)";
		Connection con=DriverManager.getConnection(jdbc_url,user,pwd);
		Statement st=con.createStatement();
		//String sql_query="insert into student values(105,"PUSPA",9000)";
		int updateCount=st.executeUpdate(query);
		System.out.println("The number of rows inserted:"+updateCount);
		con.close();
		
	}

}
