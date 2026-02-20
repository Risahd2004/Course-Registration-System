package com.crs.dao.impl;

import com.crs.dao.EnrollmentDAO;
import com.crs.enums.EnrollmentStatus;
import com.crs.model.Course;
import com.crs.model.Enrollment;
import com.crs.model.Student;
import com.crs.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class EnrollmentDAOImpl implements EnrollmentDAO {

    @Override
    public Enrollment save(Enrollment enrollment) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(enrollment);
            tx.commit();
            return enrollment;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error saving enrollment: " + e.getMessage(), e);
        }
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Enrollment merged = session.merge(enrollment);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error updating enrollment: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Enrollment enrollment) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Enrollment managed = session.contains(enrollment) ? enrollment : session.merge(enrollment);
            session.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error deleting enrollment: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Enrollment.class, id));
        }
    }

    @Override
    public List<Enrollment> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Enrollment", Enrollment.class).list();
        }
    }

    @Override
    public List<Enrollment> findByStudent(Student student) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Enrollment e WHERE e.student.id = :sid", Enrollment.class)
                    .setParameter("sid", student.getId())
                    .list();
        }
    }

    @Override
    public List<Enrollment> findByCourse(Course course) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Enrollment e WHERE e.course.id = :cid", Enrollment.class)
                    .setParameter("cid", course.getId())
                    .list();
        }
    }

    @Override
    public List<Enrollment> findByStudentAndSemester(Student student, String semester) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Enrollment e WHERE e.student.id = :sid AND e.semester = :sem",
                    Enrollment.class)
                    .setParameter("sid", student.getId())
                    .setParameter("sem", semester)
                    .list();
        }
    }

    @Override
    public List<Enrollment> findByStatus(EnrollmentStatus status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Enrollment e WHERE e.status = :status", Enrollment.class)
                    .setParameter("status", status)
                    .list();
        }
    }

    @Override
    public Optional<Enrollment> findByStudentAndCourseAndSemester(
            Student student, Course course, String semester) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Enrollment e WHERE e.student.id = :sid AND e.course.id = :cid AND e.semester = :sem",
                    Enrollment.class)
                    .setParameter("sid", student.getId())
                    .setParameter("cid", course.getId())
                    .setParameter("sem", semester)
                    .uniqueResultOptional();
        }
    }

    @Override
    public boolean existsByStudentAndCourseAndSemester(Student student, Course course, String semester) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long count = session.createQuery(
                    "SELECT COUNT(e) FROM Enrollment e WHERE e.student.id = :sid AND e.course.id = :cid AND e.semester = :sem",
                    Long.class)
                    .setParameter("sid", student.getId())
                    .setParameter("cid", course.getId())
                    .setParameter("sem", semester)
                    .uniqueResult();
            return count != null && count > 0;
        }
    }
}
