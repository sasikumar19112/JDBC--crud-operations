package com.codegnan.crudoperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateValues {
	static final String jdbc_url="jdbc:mysql://localhost:3306/crudoperations";
	static final String username="root";
	static final String password="root";


	public static void main(String[] args) {
		String updatetQuery="update person set pname=?,paddr=?,page=? where pid=?";
		try(Connection con=DriverManager.getConnection(jdbc_url,username,password);
				PreparedStatement pst=con.prepareStatement(updatetQuery)){
			
			pst.setString(1, "jai");
			pst.setString(2, "markpuram");
			pst.setInt(3, 25);
			pst.setInt(4, 299);
		int rowsAffected =pst.executeUpdate();
		if(rowsAffected == 1) {
			System.out.println("updated values sucessfully");
		}else {
			System.out.println("updated values not sucessfully");
		}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
				

	}



	}


