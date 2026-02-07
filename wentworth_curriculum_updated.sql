


-- ========================================
-- PROGRAMS
-- ========================================


-- ========================================
-- REQUIREMENT GROUPS
-- ========================================
INSERT INTO requirement_groups (program_id, group_name, required_count) VALUES
('BCOS_WIT', 'CS Core Courses', 12),
('BCOS_WIT', 'Math Courses', 7),
('BCOS_WIT', 'Co-op Courses', 3),
('BCOS_WIT', 'Computer Science Electives (choose 3)', 3),
('BCOS_WIT', 'Science Electives (choose 2)', 2);

-- ========================================
-- REQUIREMENT GROUP COURSES
-- ========================================
INSERT INTO requirement_group_courses (group_id, course_id) VALUES
(1, 'COMP1000'),
(1, 'COMP1050'),
(1, 'COMP1200'),
(1, 'COMP2000'),
(1, 'COMP2100'),
(1, 'COMP2350'),
(1, 'COMP2650'),
(1, 'COMP3350'),
(1, 'COMP3400'),
(1, 'COMP3450'),
(1, 'COMP4960'),
(1, 'COMP5500');

INSERT INTO requirement_group_courses (group_id, course_id) VALUES
(2, 'MATH1776'),
(2, 'MATH1777'),
(2, 'MATH1876'),
(2, 'MATH1877'),
(2, 'MATH2300'),
(2, 'MATH2860'),
(2, 'MATH2100');

INSERT INTO requirement_group_courses (group_id, course_id) VALUES
(3, 'COOP2500'),
(3, 'COOP3500'),
(3, 'COOP4500');

INSERT INTO requirement_group_courses (group_id, course_id) VALUES
(4, 'COMP1150'),
(4, 'COMP2150'),
(4, 'COMP2160'),
(4, 'COMP2500'),
(4, 'COMP3100'),
(4, 'COMP3125'),
(4, 'COMP3200'),
(4, 'COMP3500'),
(4, 'COMP3550'),
(4, 'COMP3575'),
(4, 'COMP3580'),
(4, 'COMP3590'),
(4, 'COMP3660'),
(4, 'COMP3750'),
(4, 'COMP4050'),
(4, 'COMP4150'),
(4, 'COMP4450'),
(4, 'COMP4460'),
(4, 'COMP4500'),
(4, 'COMP4550'),
(4, 'COMP4580'),
(4, 'COMP4590'),
(4, 'COMP4600'),
(4, 'COMP4650'),
(4, 'COMP4700'),
(4, 'COMP4750'),
(4, 'COMP4775'),
(4, 'COMP4950');

INSERT INTO requirement_group_courses (group_id, course_id) VALUES
(5, 'BIOL1000'),
(5, 'BIOL3000'),
(5, 'CHEM1100'),
(5, 'CHEM1600'),
(5, 'PHYS1250'),
(5, 'PHYS1750'),
(5, 'PHYS2000'),
(5, 'PHYS3100'),
(5, 'BIOL2990'),
(5, 'BIOL3800'),
(5, 'CHEM2990'),
(5, 'CHEM3800'),
(5, 'PHYS2990'),
(5, 'PHYS3800');

-- ========================================
-- SAMPLE STUDENT DATA
-- ========================================
INSERT INTO students (student_id, student_name, program_id, total_credits) VALUES
(10, 'Omer', 'BCOS_WIT', 8);

INSERT INTO student_completed_courses (student_id, course_id) VALUES
(10, 'COMP1000'),
(10, 'MATH1776'),
(10, 'MATH1777');
