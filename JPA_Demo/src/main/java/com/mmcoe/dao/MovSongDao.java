package com.mmcoe.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.mmcoe.entity.Movie;
import com.mmcoe.entity.Song;

public class MovSongDao {
	private EntityManagerFactory emf;

	public MovSongDao() {
		emf = Persistence.createEntityManagerFactory("MyJPA");
	}
	
	public Song saveSong(Song s, int mid) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		try {
			txn.begin();
			Movie m = mgr.find(Movie.class, mid);
			s.setMovie(m);
			mgr.persist(s);
			txn.commit();
			return s;
		} finally {
			mgr.close();
		}
	}
	
	public List<Song> findSongsByMovie(int movieId){
		String hql = "from Song where movieId =: movieId";

		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("movieId", movieId);
		return query.getResultList();
	}

	public List<Song> findSongsBySinger(String singer){
		String hql = "from Song where singer =: singer";
		
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		Query query = mgr.createQuery(hql);
		query.setParameter("singer", singer);
		return query.getResultList();
	}
	
	public List<Movie> findMovieBySongId(int sid) {
	    String hql = "SELECT s.movie FROM Song s WHERE s.songId = :sid";		
	    EntityManager mgr = emf.createEntityManager();
	    Query query = mgr.createQuery(hql);
	    query.setParameter("sid", sid);
	    return query.getResultList();
	}
}
