package com.ty.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ty.conn.ConnectionPool;

@WebServlet("/adduser")
public class adduser extends HttpServlet  {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		long phone = Long.parseLong(req.getParameter("phone"));
		String address = req.getParameter("address");
		long age = Long.parseLong(req.getParameter("age"));
		
		
		
		try {

			Connection conn = ConnectionPool.giveConnection();
			String insert = "INSERT INTO users VALUES(?,?,?,?,?)";
			PreparedStatement pstm = conn.prepareStatement(insert);
			
			pstm.setString(1, name);
			pstm.setString(2, email);
			pstm.setLong(3, phone);
			pstm.setString(4, address);
			pstm.setLong(5, age);
		
			int result = pstm.executeUpdate();

			ConnectionPool.submitConnection(conn);
			
			 if (result > 0) {
	                req.setAttribute("message", "User added successfully!");
	            } else {
	                req.setAttribute("message", "Failed to add user.");
	            }
			 
			 RequestDispatcher rd = req.getRequestDispatcher("userdetails.jsp");
			 rd.forward(req, resp);

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	

}
