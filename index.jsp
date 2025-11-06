<%@ page import="java.util.*,com.mvc.bean.BookBean,com.mvc.dao.BookDAO,com.mvc.bean.CustomerBean,com.mvc.dao.CustomerDAO,com.mvc.bean.OrderBean,com.mvc.dao.OrderDAO"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Select Book</title>

</head>
<body>
	<div class="container">
		<h2>Select a Book</h2>
		

		<form method="get" action="index.jsp">
		
			<% 
				String selectedBookID=request.getParameter("bookId");
			
			%>
			
			
			<label name="bookId">Bookid</label>
			<select name="bookId" id="bookId" onchange="this.form.submit()">
			<option value="">--select--</option>
			<% List<BookBean>list=BookDAO.getAllBooks();
				for(BookBean b:list){
			
			%>
			<option value="<%=b.getBookId()%>"
			<%=(selectedBookID!=null && selectedBookID.equals(String.valueOf(b.getBookId())))?"selected":""%>>
			<%=b.getBookId() %>
			
			
			</option>
		<% }%>
		</select>
		
		
		
		<% if(selectedBookID!=null && !selectedBookID.isEmpty()){
			BookBean selectedBook=BookDAO.getBookByID(Integer.parseInt(selectedBookID));
				if(selectedBook!=null){
		
		%>
		
		<strong>Book Id</strong>
		<%=selectedBook.getBookId()
		%>
		<strong>Book Name</strong>
		
		<%=selectedBook.getBookName() %>
		<strong>Book Author</strong>
		
		<%=selectedBook.getAuthor() %>
		
		
		
		<%}} %>
		<br>
		
		
		<label>Select Customer</label>
		<% String selectedCustomerId=request.getParameter("customerId"); %>
		
	
		<select name="customerId" id="customerId" onChange="this.form.submit()">
			<option value="">--select</option>
			
				<% List<CustomerBean>clist=CustomerDAO.getAllCustomers();
					for(CustomerBean b:clist){
					
				%>
				
				
				<option value="<%=b.getCustomerId()%>"
					<%=(selectedCustomerId!=null && selectedCustomerId.equals(String.valueOf(b.getCustomerId()))) ? "selected":"" %>
				
				>
				<%=b.getCustomerId() %>
				
				
				<%} %>
		</select>
		
		
		
		<% if(selectedCustomerId!=null && !selectedCustomerId.trim().isEmpty()){
			CustomerBean selectedCustomer=CustomerDAO.getCustomerById(Integer.parseInt(selectedCustomerId));
			if(selectedCustomer!=null){
		
			%>
		<div>
			<strong>CustomerName</strong>
			<%=selectedCustomer.getName() %>
		
		</div>
		<%}
		}%>
		
		<br><br>
		<label>Enter borrow date</label>
		<input type="date" name="dueDate" id="dueDate"> 
		<br><br>
		<label>Enter return date</label>
		<input type="date" name="returnDate" id="returnDate">
		 <input type="submit" value="save value"/>
		</form>
		
		
		
		<% String bookStr=request.getParameter("bookId");
			String customerStr=request.getParameter("customerId");
			String dueDateStr=request.getParameter("dueDate");
			String returnDateStr=request.getParameter("returnDate");
		
		
		if(bookStr!=null && customerStr!=null && dueDateStr!=null && returnDateStr!=null && !bookStr.isEmpty() && !customerStr.isEmpty() && !dueDateStr.isEmpty() && !returnDateStr.isEmpty()){
			
			
			int selectedbookId=Integer.parseInt(bookStr);
			int selectedcustomerId=Integer.parseInt(customerStr);
			int result=OrderDAO.saveOrder(selectedbookId,selectedcustomerId,dueDateStr,returnDateStr);
			
			if(result > 0) {
				out.println("<p style='color:green;'>Order saved successfully!</p>");
			} else {
				out.println("<p style='color:red;'>Failed to save order.</p>");
			}
		}
		
		
		%>
		
		<a href="viewOrders.jsp">view orders</a>
	</div>
</body>
</html>
