package com.mmcoe.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity @Table(name = "dept")
public class Department {
	@Id @Column(name = "dept_no")
	private int deptno;
	@Column(name = "dname")
	private String deptname;
	private String location;
	
//	@OneToMany(mappedBy = "dept", fetch = FetchType.EAGER, cascade = CascadeType.PERSIST,orphanRemoval = true) 
	// OR
	@OneToMany(mappedBy = "dept", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private List<Employee> emp = new ArrayList<Employee>();
	
	public Department() {
		// TODO Auto-generated constructor stub
	}
	
	public Department(int dno, String dname, String loc) {
		this.deptno = dno;
		this.deptname = dname;
		this.location = loc;
	}

	public int getDeptno() {
		return deptno;
	}

	public void setDeptno(int deptno) {
		this.deptno = deptno;
	}

	public String getDeptname() {
		return deptname;
	}

	public void setDeptname(String deptname) {
		this.deptname = deptname;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<Employee> getEmp() {
		return emp;
	}

	public void setEmp(List<Employee> emp) {
		this.emp = emp;
	}

	@Override
	public String toString() {
		return "Department [deptno=" + deptno + ", deptname=" + deptname + ", location=" + location + "]";
	}
	
}
