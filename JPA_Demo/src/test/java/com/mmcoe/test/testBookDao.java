package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mmcoe.dao.BookDao;
import com.mmcoe.entity.Books;

public class testBookDao {
	private static BookDao dao;
	
	@BeforeAll
	public static void init() {
		dao = new BookDao();
	}
	
	@Test
	public void testSave() {
		Books c = new Books(16,"Flying Pan","Frank", 260.40);
		assertNotNull(dao.save(c));
	}
	
	@Test
	public void testfind() {
		Books b = dao.find(12);
		assertNotNull(b);
		assertEquals("Metamorphisis", b.getName());
	}
	
	@Test
	public void testlist() {
		List<Books> c = dao.list();
		assertNotNull(c);
		c.forEach(System.out::println);
	}
	
	@Test
	public void testdelete() {
		boolean c = dao.delete(13);
		assertTrue(c);
	}
}
