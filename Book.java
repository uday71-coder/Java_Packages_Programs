package com.library.modal;

public class Book {
	private int bookno;
	private String title;
	private String publisher;
	private String author;
	private double cost;

	public Book() {
		super();
	}

	public Book(int bookno, String title, String publisher, String author, double cost) {
		super();
		this.bookno = bookno;
		this.title = title;
		this.publisher = publisher;
		this.author = author;
		this.cost = cost;
	}

	public int getBookno() {
		return bookno;
	}

	public void setBookno(int bookno) {
		this.bookno = bookno;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	@Override
	public String toString() {
		return "Book [bookno=" + bookno + ", title=" + title + ", publisher=" + publisher + ", author=" + author
				+ ", cost=" + cost + "]";
	}

}
