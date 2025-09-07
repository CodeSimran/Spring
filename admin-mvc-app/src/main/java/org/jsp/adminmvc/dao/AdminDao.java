package org.jsp.adminmvc.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.adminmvc.dto.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AdminDao {
	@Autowired
	private EntityManager entityManager;
	
	public Admin saveAdmin(Admin admin) {
		EntityTransaction transaction  = entityManager.getTransaction();
		entityManager.persist(admin);
		transaction.begin();
		transaction.commit();
		return admin;
	}
	
	public Admin findAdminById(int id) {
		return entityManager.find(Admin.class,id);
	}
	

	
	public Admin verifyAdmin(long phone, String password) {
		Query q = entityManager.createQuery("select a  from Admin a where a.phone=?1 and a.password=?2");
		q.setParameter(1, phone);
		q.setParameter(2, password);
		try {
			return (Admin) q.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

	public Admin verifyAdmin(String email, String password) {
		Query q = entityManager.createQuery("select a  from Admin a where a.email=?1 and a.password=?2");
		q.setParameter(1, email);
		q.setParameter(2, password);
		try {
			return (Admin) q.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

	

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

}
