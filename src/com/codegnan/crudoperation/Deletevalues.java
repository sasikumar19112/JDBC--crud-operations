package com.codegnan.crudoperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Deletevalues {
	static final String jdbc_url="jdbc:mysql://localhost:3306/crudoperations";
	static final String username="root";
	static final String password="root";

	public static void main(String[] args) {
		String deleteQuery="delete from person where pname=?";
		try(Connection con=DriverManager.getConnection(jdbc_url,username,password);
			PreparedStatement pst=con.prepareStatement(deleteQuery)	){
			pst.setString(1, "jai");
			int affectedRows=pst.executeUpdate();
			if(affectedRows == 1) {
				System.out.println("deleted values sucessfully");
			}else {
				System.out.println("deleted values not sucessfully");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	
	}

}
