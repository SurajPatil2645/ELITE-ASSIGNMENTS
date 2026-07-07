package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mmcoe.dao.MovSongDao;
import com.mmcoe.entity.Movie;
import com.mmcoe.entity.Song;

public class testMovSongDao {
	private static MovSongDao dao;
	@BeforeAll
	public static void init() {
		dao = new MovSongDao();
	}
	
	@Test
	public void testsaveSong() {
		Song s = new Song(901,"Yeh Wada Raha","Kishor Kumar");
		assertNotNull(dao.saveSong(s,1));
	}
	
	@Test
	public void testsaveSong2() {
	    Song s = new Song(902, "Zingaat", "Ajay-Atul");
	    assertNotNull(dao.saveSong(s, 2));
	}

	@Test
	public void testsaveSong3() {
	    Song s = new Song(903, "Apsara Aali", "Bela Shende");
	    assertNotNull(dao.saveSong(s, 3));
	}

	@Test
	public void testsaveSong4() {
	    Song s = new Song(904, "Mitwaa", "Shankar Mahadevan");
	    assertNotNull(dao.saveSong(s, 4));
	}

	@Test
	public void testsaveSong5() {
	    Song s = new Song(905, "Tum Hi Ho", "Arijit Singh");
	    assertNotNull(dao.saveSong(s, 3));
	}

	@Test
	public void testsaveSong6() {
	    Song s = new Song(906, "Chaiyya Chaiyya", "Sukhwinder Singh");
	    assertNotNull(dao.saveSong(s, 1));
	}
	
	@Test
	public void testfindSongsByMovie() {
		List<Song> s = dao.findSongsByMovie(1);
		assertNotNull(s);
		s.forEach(System.out::println);
		
	}
	
	@Test
	public void testfindSongsBySinger() {
		List<Song> s = dao.findSongsBySinger("Kishor Kumar");
		assertNotNull(s);
		s.forEach(System.out::println);
	}
	
	@Test
	public void testfindMovieBySongId() {
		List<Movie> m = dao.findMovieBySongId(901);
		assertNotNull(m);
		m.forEach(System.out::println);
	}
}
