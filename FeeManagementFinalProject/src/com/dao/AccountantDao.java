package com.dao;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.beans.AccountantBean;
import com.beans.StudentBean;

public class AccountantDao {
	
	public static int save(AccountantBean bean){
	    int status = 0;
	    Connection con = null;
	    PreparedStatement ps = null;
	    
	    try {
	        // 1. Load JDBC Driver (no space before "com.mysql...")
	        System.out.println("Accountant value is not inserted1");
	        Class.forName("com.mysql.cj.jdbc.Driver");  // Proper class loading
	        
	        // 2. Establish connection to the database
	        System.out.println("Accountant value is not inserted");
	        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/FeeManagement", "root", "root");
	        
	        // 3. Prepare SQL query
	        String sql = "INSERT INTO fee_accountant (name, email, password, address, contact) VALUES (?, ?, ?, ?, ?)";
	        ps = con.prepareStatement(sql);
	        
	        // 4. Set values to the prepared statement
	        ps.setString(1, bean.getName());
	        ps.setString(2, bean.getEmail());
	        ps.setString(3, bean.getPassword());
	        ps.setString(4, bean.getAddress());
	        ps.setString(5, bean.getContact());
	        
	        // 5. Execute the update
	        status = ps.executeUpdate();
	        
	        // 6. Closing connection and statement (handled in finally block)
	        System.out.println("Accountant inserted successfully.");
	        
	    } catch (Exception ex) {
	        ex.printStackTrace();
	        status = 0;  // Return 0 to indicate failure in case of an error
	    } finally {
	        // 7. Ensure resources are closed to avoid memory leaks
	        try {
	            if (ps != null) {
	                ps.close();
	            }
	            if (con != null) {
	                con.close();
	            }
	        } catch (SQLException se) {
	            se.printStackTrace();  // Log any error while closing the resources
	        }
	    }
	    
	    return status;
	}

public static boolean validate(String email,String password){
	boolean status=false;
	try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/FeeManagement","root","root");
		PreparedStatement ps=con.prepareStatement("select * from fee_accountant where email=? and password=?");
		ps.setString(1,email);
		ps.setString(2,password);
		ResultSet rs=ps.executeQuery();
		status=rs.next();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}
public static int update(AccountantBean bean){
	int status=0;
	try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/FeeManagement","root","root");
		PreparedStatement ps=con.prepareStatement("update fee_accountant set name=?,email=?,password=?,address=?,contact=? where id=?");
		ps.setString(1,bean.getName());
		ps.setString(2,bean.getEmail());
		ps.setString(3,bean.getPassword());
		ps.setString(4,bean.getAddress());
		ps.setString(5,bean.getContact());
		ps.setInt(6,bean.getId());
		status=ps.executeUpdate();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}	

public static int delete(int id){
	int status=0;
	try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/FeeManagement","root","root");
		PreparedStatement ps=con.prepareStatement("delete from fee_accountant where id=?");
		ps.setInt(1,id);
		status=ps.executeUpdate();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}

public static List<AccountantBean> getAllRecords(){
	List<AccountantBean> list=new ArrayList<AccountantBean>();
	try{
		System.out.println("Account value inserted");
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/FeeManagement","root","root");
		PreparedStatement ps=con.prepareStatement("select * from fee_accountant");
		ResultSet rs=ps.executeQuery();
		while(rs.next()){
			AccountantBean bean=new AccountantBean();
			bean.setId(rs.getInt(1));
			bean.setName(rs.getString(2));
			bean.setEmail(rs.getString(3));
			bean.setPassword(rs.getString(4));
			bean.setAddress(rs.getString(5));
			bean.setContact(rs.getString(6));
			list.add(bean);
		}
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	
	return list;
}

public static AccountantBean getRecordById(int id){
	AccountantBean bean=new AccountantBean();
	try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/FeeManagement","root","root");
		PreparedStatement ps=con.prepareStatement("select * from fee_accountant where id=?");
		ps.setInt(1,id);
		ResultSet rs=ps.executeQuery();
		while(rs.next()){
			bean.setId(rs.getInt(1));
			bean.setName(rs.getString(2));
			bean.setEmail(rs.getString(3));
			bean.setPassword(rs.getString(4));
			bean.setAddress(rs.getString(5));
			bean.setContact(rs.getString(6));
		}
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	
	return bean;
}
}
