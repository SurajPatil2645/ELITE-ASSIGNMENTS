package com.mmcoe.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.mmcoe.entity.Books;

public class BookDao {

	private static EntityManagerFactory emf;

	static {
		emf = Persistence.createEntityManagerFactory("MyJPA");
	}

	public Books save(Books b) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();

		try {
			txn.begin();
			mgr.persist(b);
			txn.commit();
			return b;
		} catch (Exception e) {
			e.printStackTrace();
			txn.rollback();
			return null;
		} finally {
			mgr.close();
		}
	}

	public Books find(int id) {
		EntityManager mgr = emf.createEntityManager();
		try {
			return mgr.find(Books.class, id);
		} finally {
			mgr.close();
		}
	}

	public List<Books> list() {
		EntityManager mgr = emf.createEntityManager();
		try {
			Query query = mgr.createQuery("From Books");
			return query.getResultList();
		} finally {
			mgr.close();
		}
	}

	public boolean delete(int id) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		
		try {
		txn.begin();
		Books c = mgr.find(Books.class, id);
		mgr.remove(c);
		txn.commit();
		return true;
		} catch (Exception e) {
			e.printStackTrace();
			txn.rollback();
			return false;
		} finally {
			mgr.close();
		}
	}
}
