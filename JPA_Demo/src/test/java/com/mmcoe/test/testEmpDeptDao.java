package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mmcoe.dao.EmpDeptDao;
import com.mmcoe.entity.Department;
import com.mmcoe.entity.Employee;

public class testEmpDeptDao {
	private static EmpDeptDao dao;
	@BeforeAll
	public static void init() {
		dao = new EmpDeptDao();
	}
	
	@Test
	public void testsaveDept() {
		Department d = new Department(60,"IT","Pune");
		assertNotNull(dao.saveDept(d));
	}
	
	@Test
	public void testsavedeptWithEmp() {
		Department d = new Department(70,"Marketing","Kolkata");
		
		Employee e1 = new Employee(112,"Nik","Manager",8800);
		Employee e2 = new Employee(113,"Ben","clerk",4300);
		
		e1.setDept(d);
		e2.setDept(d);
		
		d.getEmp().add(e1);
		d.getEmp().add(e2);
		
		assertNotNull(dao.saveDept(d));
	}
	
	@Test
	public void testsaveEmp() {
		Employee e = new Employee(111,"Suraj Patil","Technician",7800);
		assertNotNull(dao.saveEmp(e, 60));
	}
	
	@Test
	public void testfindEmp() {
		Employee e = dao.findEmp(101);
		assertNotNull(e);
		System.out.println(e);
		
		Department d = e.getDept();
		System.out.println(d);
	}
	
	@Test
	public void testfindDept() {
		Department d = dao.findDept(20);
		assertNotNull(d);
		System.out.println(d);
		
		List<Employee> e = d.getEmp();
		e.forEach(System.out::println);
	}
	
	@Test
	public void testlistEmp() {
		List<Employee> e = dao.listEmp();
		assertNotNull(e);
		e.forEach(System.out::println);
	}
	
	@Test
	public void testlistDept() {
		List<Department> d = dao.listDept();
		assertNotNull(d);
		d.forEach(System.out::println);
	}
	
	@Test
	public void testdelete() {
		boolean d = dao.deleteDept(70);
		assertTrue(d);
	}
	
	
}
