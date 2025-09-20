package com.library.modal;

public class BookIssue {
	private String issueDate;
	private int rollNo;
	private int bookNo;
	private String returnDate;

	public BookIssue() {
		super();
	}

	public BookIssue(String issueDate, int rollNo, int bookNo, String returnDate) {
		super();
		this.issueDate = issueDate;
		this.rollNo = rollNo;
		this.bookNo = bookNo;
		this.returnDate = returnDate;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public int getBookNo() {
		return bookNo;
	}

	public void setBookNo(int bookNo) {
		this.bookNo = bookNo;
	}

	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	@Override
	public String toString() {
		return "BookIssue [issueDate=" + issueDate + ", rollNo=" + rollNo + ", bookNo=" + bookNo + ", returnDate="
				+ returnDate + "]";
	}

}
