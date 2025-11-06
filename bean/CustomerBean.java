package com.mvc.bean;
import java.sql.Date;

public class CustomerBean {
	private int customerId;
	private int bookId;
	private String name;
	private Date issueDate;
	
	public int getCustomerId() {
		return customerId;
		
	}
	
	public void setCustomerId(int customerId) {
		this.customerId=customerId;
	}
	
	public int getBookId() {
		return bookId;
	}
	
	public void setBookId(int bookId) {
		this.bookId=bookId;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	
	public Date getIssueDate() {
		return issueDate;
	}
	
	public void setIssueDate(Date issueDate) {
		this.issueDate=issueDate;
	}
}
