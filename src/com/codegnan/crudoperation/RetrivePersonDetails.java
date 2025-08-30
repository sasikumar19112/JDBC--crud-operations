package com.codegnan.crudoperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RetrivePersonDetails {
	static final String jdbc_url="jdbc:mysql://localhost:3306/crudoperations";
	static final String username="root";
	static final String password="root";
	public static void main(String[] args) {
		String retriveQuery="select * from person";
		try(Connection con=DriverManager.getConnection(jdbc_url,username,password);
				PreparedStatement pst=con.prepareStatement(retriveQuery)){
			ResultSet rs=pst.executeQuery();
			System.out.println("PID\tPNAME\tPADDR\tPAGE");
			System.out.println("++++++++++++++++++++++++++");
			while(rs.next()) {
				int pid=rs.getInt(1);
				String pname=rs.getString(2);
				String paddr=rs.getString(3);
				int page=rs.getInt(4);
				System.out.println(pid+"\t"+pname+"\t"+paddr+"\t"+page);
				
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
