package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mmcoe.dao.MovCinDao;
import com.mmcoe.entity.Cinema;
import com.mmcoe.entity.Movie;
import com.mmcoe.entity.player;

public class testMovCinDao {
	private static MovCinDao dao;

	@BeforeAll
	public static void init() {
		dao = new MovCinDao();
	}

	@Test
	public void testsaveMovie() {
//		Movie m = new Movie(1,"Kanchana","Comedy");
//		assertNotNull(dao.save(m));
//		Movie m = new Movie(2, "Interstellar", "Sci-Fi");
//	    assertNotNull(dao.save(m));
//		Movie m = new Movie(3, "The Dark Knight", "Action");
//	    assertNotNull(dao.save(m));
		Movie m = new Movie(5, "Raja Shivaji", "Historical Drama");
		assertNotNull(dao.save(m));
	}

	@Test
	public void testsaveCinema() {
		Cinema c = new Cinema(101, "PVR Inox", "Pune");
		assertNotNull(dao.save(c));
	}

	@Test
	public void testsaveCinema2() {
		Cinema c = new Cinema(102, "Cinepolis", "Mumbai");
		assertNotNull(dao.save(c));
	}

	@Test
	public void testsaveCinema3() {
		Cinema c = new Cinema(103, "Inox Bund Garden", "Pune");
		assertNotNull(dao.save(c));
	}

	@Test
	public void testsaveCinema4() {
		Cinema c = new Cinema(104, "Carnival Cinemas", "Delhi");
		assertNotNull(dao.save(c));
	}

	@Test
	public void testaddMovCin() {
//		assertTrue(dao.addMovieToCinema(1,101));
		assertTrue(dao.addMovieToCinema(2, 102));
		assertTrue(dao.addMovieToCinema(3, 103));
		assertTrue(dao.addMovieToCinema(4, 104));
	}

	@Test
	public void testFindByTitle() {
		List<Cinema> c = dao.findByMovieTitle("Kanchana");
		assertNotNull(c);
		c.forEach(System.out::println);
	}
	
	@Test
	public void testFindByGenre() {
		List<Movie> c = dao.findByGenre("Action");
		assertNotNull(c);
		c.forEach(System.out::println);
	}
	
	@Test
	public void testFindByCity() {
		List<Cinema> c = dao.findByCity("Pune");
		assertNotNull(c);
		c.forEach(System.out::println);
	}
	
	@Test
	public void testFindMovieByCity() {
		List<Movie> c = dao.findMovieByCity("Pune");
		assertNotNull(c);
		c.forEach(System.out::println);
	}
}
