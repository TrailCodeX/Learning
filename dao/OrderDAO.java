package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mvc.bean.OrderBean;

public class OrderDAO {
	static Connection con;
	public static int saveOrder(int bookStr,int customerStr,String dueDateStr,String returnDateStr){
		int status=0;
		
		
		try {
			DBDAO.connect();
			con=DBDAO.dbCon;
			String sql="INSERT INTO orders(book_id,customer_id,due_date,return_date) VALUES(?,?,?,?)";
			PreparedStatement pst=con.prepareStatement(sql);
			pst.setInt(1, bookStr);
			pst.setInt(2, customerStr);
			pst.setString(3, dueDateStr);
			pst.setString(4, returnDateStr);
			
			status=pst.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		return status;
	}
	
	public static List<OrderBean>getAllOrders(){
		List<OrderBean>list=new ArrayList<>();
		
		
		try {
			DBDAO.connect();
			con=DBDAO.dbCon;
			String sql="SELECT b.book_name,c.name,o.due_date,o.return_date FROM orders o INNER JOIN book b ON o.book_id=b.book_id INNER JOIN customer c on o.customer_id=c.customer_id WHERE order_id=?";
			PreparedStatement pst=con.prepareStatement(sql);
			ResultSet rs=pst.executeQuery();
			
			while(rs.next()) {
				OrderBean o=new OrderBean();
				o.setBookId(rs.getInt("book_id"));
				o.setCustomerId(rs.getInt("customer_id"));
				o.setDueDate(rs.getDate("due_date"));
				o.setReturnDate(rs.getDate("return_date"));
				
				list.add(o);
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
				
		
		
		
		return list;
	}
}
