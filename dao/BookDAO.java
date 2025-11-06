package com.mvc.dao;

import java.sql.*;
import java.util.*;
import com.mvc.bean.BookBean;

public class BookDAO {

   public static List<BookBean> getAllBooks(){
	   List<BookBean>list=new ArrayList<>();
	   
	   try {
		   DBDAO.connect();
		   Connection con=DBDAO.dbCon;
		   
		   String sql="SELECT * from book";
		   PreparedStatement pst=con.prepareStatement(sql);
		   ResultSet rs=pst.executeQuery();
		   
		   while(rs.next()) {
			   BookBean b=new BookBean();
			   b.setBookId(rs.getInt("book_id"));
			   b.setBookName(rs.getString("book_name"));
			   
			   list.add(b);
			   
		   }
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   
	   
	   return list;
   }
   
   
   public static BookBean getBookByID(int id) {
	   BookBean b=new BookBean();
	   
	   try {
		   DBDAO.connect();
		   Connection con=DBDAO.dbCon;
		   
		   String sql="SELECT * FROM book WHERE book_id=?";
		   PreparedStatement ps=con.prepareStatement(sql);
		   
		   ps.setInt(1, id);
		   ResultSet rs=ps.executeQuery();
		   
		   
		   if(rs.next()) {
			   b.setBookId(rs.getInt("book_id"));
			   b.setBookName(rs.getString("book_name"));
			   b.setAuthor(rs.getString("author"));
			   
		   }
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   
	   
	   return b;
   }
}
