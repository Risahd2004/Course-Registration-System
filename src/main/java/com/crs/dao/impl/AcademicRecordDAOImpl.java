package com.crs.dao.impl;

import com.crs.dao.AcademicRecordDAO;
import com.crs.model.AcademicRecord;
import com.crs.model.Course;
import com.crs.model.Student;
import com.crs.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class AcademicRecordDAOImpl implements AcademicRecordDAO {

    @Override
    public AcademicRecord save(AcademicRecord record) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(record);
            tx.commit();
            return record;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error saving academic record: " + e.getMessage(), e);
        }
    }

    @Override
    public AcademicRecord update(AcademicRecord record) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            AcademicRecord merged = session.merge(record);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error updating academic record: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(AcademicRecord record) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            AcademicRecord managed = session.contains(record) ? record : session.merge(record);
            session.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error deleting academic record: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<AcademicRecord> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(AcademicRecord.class, id));
        }
    }

    @Override
    public List<AcademicRecord> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM AcademicRecord", AcademicRecord.class).list();
        }
    }

    @Override
    public List<AcademicRecord> findByStudent(Student student) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM AcademicRecord ar WHERE ar.student.id = :sid ORDER BY ar.semester",
                    AcademicRecord.class)
                    .setParameter("sid", student.getId())
                    .list();
        }
    }

    @Override
    public List<AcademicRecord> findByCourse(Course course) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM AcademicRecord ar WHERE ar.course.id = :cid",
                    AcademicRecord.class)
                    .setParameter("cid", course.getId())
                    .list();
        }
    }

    @Override
    public List<AcademicRecord> findByStudentAndSemester(Student student, String semester) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM AcademicRecord ar WHERE ar.student.id = :sid AND ar.semester = :sem",
                    AcademicRecord.class)
                    .setParameter("sid", student.getId())
                    .setParameter("sem", semester)
                    .list();
        }
    }

    @Override
    public boolean hasCompletedCourse(Student student, Course course) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long count = session.createQuery(
                    "SELECT COUNT(ar) FROM AcademicRecord ar WHERE ar.student.id = :sid AND ar.course.id = :cid",
                    Long.class)
                    .setParameter("sid", student.getId())
                    .setParameter("cid", course.getId())
                    .uniqueResult();
            return count != null && count > 0;
        }
    }
}
