package com.crs.dao.impl;

import com.crs.dao.CourseDAO;
import com.crs.model.Course;
import com.crs.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class CourseDAOImpl implements CourseDAO {

    @Override
    public Course save(Course course) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(course);
            tx.commit();
            return course;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error saving course: " + e.getMessage(), e);
        }
    }

    @Override
    public Course update(Course course) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Course merged = session.merge(course);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error updating course: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Course course) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Course managed = session.contains(course) ? course : session.merge(course);
            session.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error deleting course: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Course> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Course.class, id));
        }
    }

    @Override
    public List<Course> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Course c ORDER BY c.courseCode", Course.class).list();
        }
    }

    @Override
    public Optional<Course> findByCourseCode(String courseCode) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Course c WHERE c.courseCode = :code", Course.class)
                    .setParameter("code", courseCode)
                    .uniqueResultOptional();
        }
    }

    @Override
    public List<Course> findByDepartment(String department) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Course c WHERE c.department = :dept ORDER BY c.courseCode", Course.class)
                    .setParameter("dept", department)
                    .list();
        }
    }

    @Override
    public List<Course> searchByTitle(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Course c WHERE LOWER(c.title) LIKE :kw OR LOWER(c.courseCode) LIKE :kw",
                    Course.class)
                    .setParameter("kw", "%" + keyword.toLowerCase() + "%")
                    .list();
        }
    }

    @Override
    public boolean existsByCourseCode(String courseCode) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long count = session.createQuery(
                    "SELECT COUNT(c) FROM Course c WHERE c.courseCode = :code", Long.class)
                    .setParameter("code", courseCode)
                    .uniqueResult();
            return count != null && count > 0;
        }
    }
}
