package com.mmcoe.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.mmcoe.entity.Department;
import com.mmcoe.entity.player;
import com.mmcoe.entity.team;

public class TeamPlayerDao {
	private static EntityManagerFactory emf;

	static {
		emf = Persistence.createEntityManagerFactory("MyJPA");
	}

	public team saveTeam(team t) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		try {
			txn.begin();
			mgr.persist(t);
			txn.commit();
			return t;
		} finally {
			mgr.close();
		}
	}

	public player savePlayer(player p, String code) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		try {
			txn.begin();
			team t = mgr.find(team.class, code);
			p.setTeam(t);
			mgr.persist(p);
			txn.commit();
			return p;
		} finally {
			mgr.close();
		}
	}
	
	public team findTeam(String code) {
		EntityManager mgr = emf.createEntityManager();
		try {
			team t = mgr.find(team.class, code);
			t.getPlayers().size();
			return t;
		} finally {
			mgr.close();
		}
	}
	
	public player findPlayer(int jno) {
		EntityManager mgr = emf.createEntityManager();
		try {
			return mgr.find(player.class, jno);
		} finally {
			mgr.close();
		}
	}
	
	public boolean deleteTeam(String code) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		
		txn.begin();
		team d = mgr.find(team.class, code);
		mgr.remove(d);
		txn.commit();
		return true;
	}
	
	public boolean deletePlayer(int jno) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		
		txn.begin();
		player d = mgr.find(player.class, jno);
		mgr.remove(d);
		txn.commit();
		return true;
	}
	
	public List<player> findPlayerByRole(String role){
		String hql = "From player where role =: role";
		
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("role", role);
		return query.getResultList();
	}
	
	public List<player> findPlayerByBidRange(double min, double max){
		String hql = "From player where bidAmount between :min and :max";
		
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("min", min);
		query.setParameter("max", max);
		return query.getResultList();
	}
}
