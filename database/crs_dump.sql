-- ============================================================
-- Course Registration System – MySQL Sample Data Dump
-- Run AFTER the application starts once (tables auto-created)
-- ============================================================

USE course_registration_db;

-- -------------------------------------------------------
-- Sample Courses
-- -------------------------------------------------------
INSERT IGNORE INTO courses (course_code, title, credit_hours, department, description, max_enrollment, active)
VALUES
  ('CS101',  'Introduction to Programming',      3, 'Computer Science',  'Basics of programming using Java.',                           40, true),
  ('CS102',  'Data Structures & Algorithms',     3, 'Computer Science',  'Arrays, linked lists, trees, graphs, sorting, searching.',    35, true),
  ('CS201',  'Object Oriented Programming',      3, 'Computer Science',  'OOP concepts: inheritance, polymorphism, encapsulation.',     35, true),
  ('CS301',  'Database Management Systems',      3, 'Computer Science',  'Relational databases, SQL, normalization.',                   30, true),
  ('CS302',  'Software Engineering',             3, 'Computer Science',  'SDLC, design patterns, testing, agile methodology.',         30, true),
  ('MATH101','Discrete Mathematics',             3, 'Mathematics',       'Logic, sets, relations, graph theory.',                       40, true),
  ('MATH201','Linear Algebra',                   3, 'Mathematics',       'Vectors, matrices, eigenvalues.',                             35, true),
  ('SE101',  'Web Application Development',      3, 'Software Engineering','HTML, CSS, JavaScript, REST APIs.',                        30, true);

-- Prerequisites: CS102 requires CS101, CS201 requires CS101
INSERT IGNORE INTO course_prerequisites (course_id, prerequisite_id)
SELECT c.id, p.id FROM courses c, courses p
WHERE c.course_code = 'CS102' AND p.course_code = 'CS101';

INSERT IGNORE INTO course_prerequisites (course_id, prerequisite_id)
SELECT c.id, p.id FROM courses c, courses p
WHERE c.course_code = 'CS201' AND p.course_code = 'CS101';

INSERT IGNORE INTO course_prerequisites (course_id, prerequisite_id)
SELECT c.id, p.id FROM courses c, courses p
WHERE c.course_code = 'CS301' AND p.course_code = 'CS102';

-- -------------------------------------------------------
-- Note: Users are seeded by DataInitializer on app start.
-- After running the app, you can insert sample data below.
-- (Passwords are BCrypt hashed – use the app to register)
-- -------------------------------------------------------

-- -------------------------------------------------------
-- Quick verification queries
-- -------------------------------------------------------
-- SELECT * FROM users;
-- SELECT * FROM courses;
-- SELECT * FROM enrollments;
-- SELECT * FROM academic_records;
