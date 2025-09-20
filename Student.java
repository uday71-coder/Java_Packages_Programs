package com.library.modal;

public class Student {
	private int rollNo;
	private String name;
	private String branch;
	private long mobile;
	private int sem;

	public Student() {
		super();
	}

	public Student(int rollNo, String name, String branch, long mobile, int sem) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.branch = branch;
		this.mobile = mobile;
		this.sem = sem;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	public int getSem() {
		return sem;
	}

	public void setSem(int sem) {
		this.sem = sem;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", branch=" + branch + ", mobile=" + mobile + ", sem="
				+ sem + "]";
	}

}
