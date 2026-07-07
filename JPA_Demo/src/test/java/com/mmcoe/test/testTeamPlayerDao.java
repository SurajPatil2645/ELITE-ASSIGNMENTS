package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mmcoe.dao.TeamPlayerDao;
import com.mmcoe.entity.Department;
import com.mmcoe.entity.Employee;
import com.mmcoe.entity.player;
import com.mmcoe.entity.team;

public class testTeamPlayerDao {
	private static TeamPlayerDao dao;
	@BeforeAll
	public static void init() {
		dao = new TeamPlayerDao();
	}
	
	@Test
	public void testsaveTeam() {
		team t = new team("mi","Mumbai Indians","Anant Ambani");
		assertNotNull(dao.saveTeam(t));
	}
	
	@Test
	public void testsavePlayer() {
		player p = new player(45,"Rohit Sharma","Batter",18);
		assertNotNull(dao.savePlayer(p, "mi"));
	}
	
	@Test
	public void testfindTeam() {
		team t = dao.findTeam("rcb");
		assertNotNull(t);
		System.out.println(t);
		
		Set<player> p = t.getPlayers();
		p.forEach(System.out::println);
	}
	
	@Test
	public void testfindPlayer() {
		player p = dao.findPlayer(18);
		assertNotNull(p);
		System.out.println(p);
		
		team t = p.getTeam();
		System.out.println(t);
	}
	
	@Test
	public void testdeletePlayer() {
		assertTrue(dao.deletePlayer(45));
	}
	
	@Test
	public void testdeleteTeam() {
		assertTrue(dao.deleteTeam("mi"));
	}
	
	@Test
	public void testfindByRole() {
		List<player> p = dao.findPlayerByRole("Batter");
		assertNotNull(p);
		p.forEach(System.out::println);
	}
	
	@Test
	public void testfindByBidAmount() {
		List<player> p = dao.findPlayerByBidRange(10,21);
		assertNotNull(p);
		p.forEach(System.out::println);
	}
}
