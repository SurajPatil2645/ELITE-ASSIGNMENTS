package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mmcoe.dao.CustomerDao;
import com.mmcoe.entity.Customer;

public class testCustomerDao {
	private static CustomerDao dao;
	
	@BeforeAll
	public static void init() {
		dao = new CustomerDao();
	}
	
//	@Test
//	public void testSave() {
//		Customer c = new Customer(13,"Frank","FairFax");
//		assertNotNull(dao.save(c));
//	}
	
	@Test
	public void testfind() {
		Customer c = dao.find(1);
		assertNotNull(c);
		assertEquals("Suraj", c.getCustName());
	}
	
	@Test
	public void testlist() {
		List<Customer> c = dao.list();
		assertNotNull(c);
		c.forEach(System.out::println);
	}
	
	@Test
	public void testdelete() {
		boolean c = dao.delete(13);
		assertTrue(c);
	}
}
