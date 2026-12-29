package com.cdac;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDao {
	SessionFactory factory;
	Transaction tx;
	int result;
	// create SessionFactory
	public StudentDao() {
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		config.addAnnotatedClass(Student.class);
		factory = config.buildSessionFactory();
	}
	
	// Register Student
	public int registerStudent(Student s) {
		result = 0;
		tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			session.persist(s);
			tx.commit();
			result = 1;
		}catch(Exception e) {
			if (tx != null && tx.isActive()) {
                tx.rollback();
            }
			e.printStackTrace();
		}
		return result;
	}
	
	// View All Student
	public List<Student> getAllStudents(){
		List<Student> list = new ArrayList<>();
		try(Session session = factory.openSession()){
			list = session.createQuery("from Student",Student.class).getResultList();
		}catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	// Update Student
	public int updateStudnet(Student s) {
		result = 0;
		tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			session.merge(s);
			tx.commit();
			result = 1;
		}catch (Exception e) {
			if (tx != null && tx.isActive()) {
                tx.rollback();
            }
			e.printStackTrace();
		}
		return result;
	}
	
	// Delete Student
	public int deleteStudent(int id) {
		result = 0;
		tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			Student s = session.get(Student.class, id);
			if(s != null) {
				session.remove(s);
				tx.commit();
				result = 1;
			}else {
				tx.rollback();
			}
		}catch (Exception e) {
			if(tx != null && tx.isActive()) {
				tx.rollback();
			}
			e.printStackTrace();
		}
		return result;
	}
	
	// Get Student By ID
	public Student getStudent(int id) {
		Student student = null;
		try(Session session = factory.openSession()){
			student = session.get(Student.class, id);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return student;
	}
	
	//Close SessionFactory When Application Stops
	
	public void destroy() {
		if(factory != null) {
			tx.rollback();
		}
	}
}










