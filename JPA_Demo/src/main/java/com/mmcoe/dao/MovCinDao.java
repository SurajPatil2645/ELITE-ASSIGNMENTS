package com.mmcoe.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.mmcoe.entity.Cinema;
import com.mmcoe.entity.Movie;

public class MovCinDao {
	private EntityManagerFactory emf;

	public MovCinDao() {
		emf = Persistence.createEntityManagerFactory("MyJPA");
	}

	public Object save(Object obj) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();

		txn.begin();
		mgr.persist(obj);
		txn.commit();
		return obj;
	}

	public boolean addMovieToCinema(int mid, int cid) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();

		txn.begin();
		Movie m = mgr.find(Movie.class, mid);
		Cinema c = mgr.find(Cinema.class, cid);

		c.getMovies().add(m);
		txn.commit();
		return true;
	}

	public List<Cinema> findByMovieTitle(String name) {
		String hql = "SELECT c FROM Cinema c JOIN c.movies m WHERE m.title = :name";

		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("name", name);
		return query.getResultList();
	}

	public List<Movie> findByGenre(String genre) {
		String hql = "FROM Movie where genre = :genre";

		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("genre", genre);
		return query.getResultList();
	}

	public List<Cinema> findByCity(String city) {
		String hql = "FROM Cinema where location = :city";

		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("city", city);
		return query.getResultList();
	}

	public List<Movie> findMovieByCity(String city) {
		String hql = "SELECT m FROM Movie m JOIN m.cinemas c WHERE c.location =: city";

		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("city", city);
		return query.getResultList();
	}
}
