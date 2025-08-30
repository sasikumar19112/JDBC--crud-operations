package com.codegnan.crudoperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertValues {
	static final String jdbc_url="jdbc:mysql://localhost:3306/crudoperations";
	static final String username="root";
	static final String password="root";

	public static void main(String[] args) {
		String insertQuery="insert into person(pid,pname,paddr,page)values(?,?,?,?)";
		try(Connection con=DriverManager.getConnection(jdbc_url,username,password);
				PreparedStatement pst=con.prepareStatement(insertQuery)){
			pst.setInt(1, 299);
			pst.setString(2, "kumar");
			pst.setString(3, "hyd");
			pst.setInt(4, 23);
			pst.setInt(1, 399);
			pst.setString(2, "nani");
			pst.setString(3, "macharla");
			pst.setInt(4, 20);
		int rowsAffected =pst.executeUpdate();
		if(rowsAffected==1) {
			System.out.println("insert values sucessfully");
		}else {
			System.out.println("inserted values not sucessfully");
		}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
				

	}

}
