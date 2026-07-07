package com.mmcoe.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.mmcoe.entity.Department;
import com.mmcoe.entity.Employee;

public class EmpDeptDao {
	private static EntityManagerFactory emf;
	
	static {
		emf = Persistence.createEntityManagerFactory("MyJPA");
	}
	
	public Department saveDept(Department d) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		
		txn.begin();
		mgr.persist(d);
		txn.commit();
		return d;
	}
	
	public Employee saveEmp(Employee e,int deptno) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		
		txn.begin();
		Department d = mgr.find(Department.class, deptno);
		e.setDept(d);
		mgr.persist(e);
		txn.commit();
		return e;
	}
	
	public Employee findEmp(int id) {
		EntityManager mgr = emf.createEntityManager();
		try {
			return mgr.find(Employee.class, id);
		} finally {
			mgr.close();
		}
	}
	
	public Department findDept(int id) {
		EntityManager mgr = emf.createEntityManager();
		try {
			Department d = mgr.find(Department.class, id);
			d.getEmp().size();
			return d;
		} finally {
			mgr.close();
		}
	}
	
	public List<Employee> listEmp(){
		EntityManager mgr = emf.createEntityManager();
		try {
			Query query = mgr.createQuery("from Employee");
			return query.getResultList();
		} finally {
			mgr.close();
		}
	}
	
	public List<Department> listDept(){
		EntityManager mgr = emf.createEntityManager();
		try {
			Query query = mgr.createQuery("from Department");
			return query.getResultList();
		} finally {
			mgr.close();
		}
	}
	
	public boolean deleteDept(int deptno) {
		EntityManager mgr = emf.createEntityManager();
		EntityTransaction txn = mgr.getTransaction();
		
		txn.begin();
		Department d = mgr.find(Department.class, deptno);
		mgr.remove(d);
		txn.commit();
		return true;
	}
}

