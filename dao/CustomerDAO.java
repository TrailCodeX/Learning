package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mvc.bean.CustomerBean;

public class CustomerDAO {

		static Connection con=null;
		
		public static List<CustomerBean>getAllCustomers(){
			List<CustomerBean>list=new ArrayList<>();
			
			try {
				DBDAO.connect();
				con=DBDAO.dbCon;
				 
				String sql="SELECT * FROM customer";
				PreparedStatement pst=con.prepareStatement(sql);
				ResultSet rs=pst.executeQuery();
				
				
				
				while(rs.next()) {
					CustomerBean b=new CustomerBean();
					b.setCustomerId(rs.getInt("customer_id"));
					b.setName(rs.getString("name"));
					list.add(b);
				}
				
			}catch(Exception e) {
				e.printStackTrace();
			}
			return list;
			
		}
		
		public static CustomerBean getCustomerById(int cid) {
			CustomerBean b=new CustomerBean();
			try {
				DBDAO.connect();
				con=DBDAO.dbCon;
				String sql="SELECT * FROM customer WHERE customer_id=?";
				PreparedStatement pst=con.prepareStatement(sql);
				pst.setInt(1, cid);
				ResultSet rs=pst.executeQuery();
				
				if(rs.next()) {
					b.setCustomerId(rs.getInt("customer_id"));
					b.setName(rs.getString("name"));
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			return b;
		}
}
