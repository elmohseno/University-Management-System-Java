-- University Management System SQL Schema

-- Drop tables if they exist (for easy re-creation)
DROP TABLE IF EXISTS advisor, classroom, course, department, instructor, prereq, section, student, takes, teaches, timeslot, admin;

-- Admin table
CREATE TABLE admin (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL
);

-- Department table
CREATE TABLE department (
    dept_name VARCHAR(50) PRIMARY KEY,
    building VARCHAR(50) NOT NULL,
    budget DECIMAL(12,2) NOT NULL
);

-- Classroom table
CREATE TABLE classroom (
    building VARCHAR(50) NOT NULL,
    room_number INT NOT NULL,
    capacity INT NOT NULL,
    PRIMARY KEY (building, room_number)
);

-- Instructor table
CREATE TABLE instructor (
    ID INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    dept_name VARCHAR(50) NOT NULL,
    salary DECIMAL(10,2) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    FOREIGN KEY (dept_name) REFERENCES department(dept_name)
);

-- Student table
CREATE TABLE student (
    ID INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    dept_name VARCHAR(50) NOT NULL,
    tot_cred INT NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    FOREIGN KEY (dept_name) REFERENCES department(dept_name)
);

-- Course table
CREATE TABLE course (
    course_id VARCHAR(10) PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    dept_name VARCHAR(50) NOT NULL,
    credits INT NOT NULL,
    FOREIGN KEY (dept_name) REFERENCES department(dept_name)
);

-- Prereq table
CREATE TABLE prereq (
    course_id VARCHAR(10) NOT NULL,
    prereq_id VARCHAR(10) NOT NULL,
    PRIMARY KEY (course_id, prereq_id),
    FOREIGN KEY (course_id) REFERENCES course(course_id),
    FOREIGN KEY (prereq_id) REFERENCES course(course_id)
);

-- Section table
CREATE TABLE section (
    course_id VARCHAR(10) NOT NULL,
    sec_id INT NOT NULL,
    semester VARCHAR(10) NOT NULL,
    year INT NOT NULL,
    building VARCHAR(50) NOT NULL,
    room_number INT NOT NULL,
    time_slot_id CHAR(1) NOT NULL,
    PRIMARY KEY (course_id, sec_id, semester, year),
    FOREIGN KEY (course_id) REFERENCES course(course_id),
    FOREIGN KEY (building, room_number) REFERENCES classroom(building, room_number)
);

-- Teaches table
CREATE TABLE teaches (
    ID INT NOT NULL,
    course_id VARCHAR(10) NOT NULL,
    sec_id INT NOT NULL,
    semester VARCHAR(10) NOT NULL,
    year INT NOT NULL,
    PRIMARY KEY (ID, course_id, sec_id, semester, year),
    FOREIGN KEY (ID) REFERENCES instructor(ID),
    FOREIGN KEY (course_id, sec_id, semester, year) REFERENCES section(course_id, sec_id, semester, year)
);

-- Takes table
CREATE TABLE takes (
    ID INT NOT NULL,
    course_id VARCHAR(10) NOT NULL,
    sec_id INT NOT NULL,
    semester VARCHAR(10) NOT NULL,
    year INT NOT NULL,
    grade VARCHAR(2),
    PRIMARY KEY (ID, course_id, sec_id, semester, year),
    FOREIGN KEY (ID) REFERENCES student(ID),
    FOREIGN KEY (course_id, sec_id, semester, year) REFERENCES section(course_id, sec_id, semester, year)
);

-- Advisor table
CREATE TABLE advisor (
    s_ID INT PRIMARY KEY,
    i_ID INT,
    FOREIGN KEY (s_ID) REFERENCES student(ID),
    FOREIGN KEY (i_ID) REFERENCES instructor(ID)
);

-- Timeslot table
CREATE TABLE timeslot (
    time_slot_id CHAR(1) NOT NULL,
    day CHAR(1) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    PRIMARY KEY (time_slot_id, day, start_time)
);

-- Insert initial admin
INSERT INTO admin (username, password, name) VALUES ('admin', 'admin', 'Administrator');

-- Insert departments
INSERT INTO department VALUES
('Biology', 'Watson', 90000.00),
('Comp. Sci.', 'Taylor', 100000.00),
('Elec. Eng.', 'Taylor', 85000.00),
('Finance', 'Painter', 120000.00),
('History', 'Painter', 50000.00),
('Music', 'Packard', 80000.00),
('Physics', 'Watson', 70000.00);

-- Insert classrooms
INSERT INTO classroom VALUES
('Packard', 101, 500),
('Painter', 514, 10),
('Taylor', 3128, 70),
('Watson', 100, 30),
('Watson', 120, 50);

-- Insert instructors (with usernames and passwords)
INSERT INTO instructor VALUES
(10101, 'Srinivasan', 'Comp. Sci.', 65000.00, 'srinivasan', 'pass1'),
(12121, 'Wu', 'Finance', 90000.00, 'wu', 'pass2'),
(15151, 'Mozart', 'Music', 40000.00, 'mozart', 'pass3'),
(22222, 'Einstein', 'Physics', 95000.00, 'einstein', 'pass4'),
(32343, 'El Said', 'History', 60000.00, 'elsaid', 'pass5'),
(33456, 'Gold', 'Physics', 87000.00, 'gold', 'pass6'),
(45565, 'Katz', 'Comp. Sci.', 75000.00, 'katz', 'pass7'),
(58583, 'Califieri', 'History', 62000.00, 'califieri', 'pass8'),
(76543, 'Singh', 'Finance', 80000.00, 'singh', 'pass9'),
(76766, 'Crick', 'Biology', 72000.00, 'crick', 'pass10'),
(83821, 'Brandt', 'Comp. Sci.', 92000.00, 'brandt', 'pass11'),
(98345, 'Kim', 'Elec. Eng.', 80000.00, 'kim', 'pass12');

-- Insert students (with usernames and passwords)
INSERT INTO student VALUES
(00128, 'Zhang', 'Comp. Sci.', 102, 'zhang', 'pass1'),
(12345, 'Shankar', 'Comp. Sci.', 32, 'shankar', 'pass2'),
(19991, 'Brandt', 'History', 80, 'brandt', 'pass3'),
(23121, 'Chavez', 'Finance', 110, 'chavez', 'pass4'),
(44553, 'Peltier', 'Physics', 56, 'peltier', 'pass5'),
(45678, 'Levy', 'Physics', 46, 'levy', 'pass6'),
(54321, 'Williams', 'Comp. Sci.', 54, 'williams', 'pass7'),
(55739, 'Sanchez', 'Music', 38, 'sanchez', 'pass8'),
(70557, 'Snow', 'Physics', 0, 'snow', 'pass9'),
(76543, 'Brown', 'Comp. Sci.', 58, 'brown', 'pass10'),
(76653, 'Aoi', 'Elec. Eng.', 60, 'aoi', 'pass11'),
(98765, 'Bourikas', 'Elec. Eng.', 98, 'bourikas', 'pass12'),
(98988, 'Tanaka', 'Biology', 120, 'tanaka', 'pass13');

-- Insert courses
INSERT INTO course VALUES
('BIO-101', 'Intro. to Biology', 'Biology', 4),
('BIO-301', 'Genetics', 'Biology', 4),
('BIO-399', 'Computational Biology', 'Biology', 3),
('CS-101', 'Intro. to Computer Science', 'Comp. Sci.', 4),
('CS-190', 'Game Design', 'Comp. Sci.', 3),
('CS-315', 'Robotics', 'Comp. Sci.', 3),
('CS-319', 'Image Processing', 'Comp. Sci.', 3),
('CS-347', 'Database System Concepts', 'Comp. Sci.', 3),
('EE-181', 'Intro. to Digital Systems', 'Elec. Eng.', 3),
('FIN-201', 'Investment Banking', 'Finance', 3),
('HIS-351', 'World History', 'History', 3),
('MU-199', 'Music Video Production', 'Music', 3),
('PHY-101', 'Physical Principles', 'Physics', 4);

-- Insert prereqs
INSERT INTO prereq VALUES
('BIO-301', 'BIO-101'),
('BIO-399', 'BIO-101'),
('CS-190', 'CS-101'),
('CS-315', 'CS-101'),
('CS-319', 'CS-101'),
('CS-347', 'CS-101'),
('EE-181', 'PHY-101');

-- Insert sections
INSERT INTO section VALUES
('BIO-101', 1, 'Summer', 2009, 'Painter', 514, 'B'),
('BIO-301', 1, 'Summer', 2010, 'Painter', 514, 'A'),
('CS-101', 1, 'Fall', 2009, 'Packard', 101, 'H'),
('CS-101', 1, 'Spring', 2010, 'Packard', 101, 'F'),
('CS-190', 1, 'Spring', 2009, 'Taylor', 3128, 'E'),
('CS-315', 1, 'Spring', 2010, 'Watson', 120, 'D'),
('CS-319', 1, 'Spring', 2010, 'Watson', 100, 'B'),
('CS-347', 1, 'Fall', 2009, 'Taylor', 3128, 'A'),
('CS-347', 1, 'Spring', 2010, 'Taylor', 3128, 'C'),
('EE-181', 1, 'Spring', 2010, 'Taylor', 3128, 'C'),
('FIN-201', 1, 'Spring', 2010, 'Packard', 101, 'D'),
('HIS-351', 1, 'Spring', 2010, 'Painter', 514, 'C'),
('MU-199', 1, 'Spring', 2010, 'Packard', 101, 'B'),
('PHY-101', 1, 'Fall', 2009, 'Watson', 100, 'A');

-- Insert timeslots
INSERT INTO timeslot VALUES
('A', 'F', '08:00:00', '08:50:00'),
('A', 'M', '08:00:00', '08:50:00'),
('A', 'W', '08:00:00', '08:50:00'),
('B', 'F', '09:00:00', '09:50:00'),
('B', 'M', '09:00:00', '09:50:00'),
('B', 'W', '09:00:00', '09:50:00'),
('C', 'F', '11:00:00', '11:50:00'),
('C', 'M', '11:00:00', '11:50:00'),
('C', 'W', '11:00:00', '11:50:00'),
('D', 'F', '13:00:00', '13:50:00'),
('D', 'M', '13:00:00', '13:50:00'),
('D', 'W', '13:00:00', '13:50:00'),
('E', 'T', '14:30:00', '15:45:00'),
('E', 'R', '14:30:00', '15:45:00'),
('F', 'T', '16:00:00', '16:50:00'),
('F', 'R', '16:00:00', '16:50:00'),
('G', 'F', '16:00:00', '16:50:00'),
('G', 'M', '16:00:00', '16:50:00'),
('G', 'W', '16:00:00', '16:50:00'),
('H', 'F', '12:00:00', '12:30:00');

-- Insert advisor data
INSERT INTO advisor VALUES
(00128, NULL),
(12345, NULL),
(23121, NULL),
(44553, NULL),
(45678, NULL),
(76543, NULL),
(76653, NULL),
(98765, NULL),
(98988, NULL);

-- Insert takes data
INSERT INTO takes VALUES
(00128, 'CS-101', 1, 'Fall', 2009, 'A'),
(00128, 'CS-347', 1, 'Fall', 2009, 'A'),
(12345, 'CS-101', 1, 'Fall', 2009, 'C'),
(12345, 'CS-315', 1, 'Spring', 2010, 'A'),
(19991, 'HIS-351', 1, 'Spring', 2010, 'B'),
(23121, 'FIN-201', 1, 'Spring', 2010, 'C+'),
(44553, 'PHY-101', 1, 'Fall', 2009, 'B-'),
(45678, 'CS-101', 1, 'Fall', 2009, 'B+'),
(45678, 'CS-319', 1, 'Spring', 2010, 'B'),
(54321, 'CS-101', 1, 'Spring', 2010, 'A'),
(55739, 'MU-199', 1, 'Spring', 2010, 'A-'),
(76543, 'CS-101', 1, 'Fall', 2009, 'A'),
(76543, 'CS-319', 1, 'Spring', 2010, 'A'),
(76653, 'EE-181', 1, 'Spring', 2010, 'C'),
(98765, 'CS-101', 1, 'Spring', 2010, 'C-'),
(98988, 'BIO-101', 1, 'Summer', 2009, 'A'),
(98988, 'BIO-301', 1, 'Summer', 2010, 'A');

-- Insert teaches data (sample assignments)
INSERT INTO teaches VALUES
(10101, 'CS-101', 1, 'Fall', 2009),
(10101, 'CS-101', 1, 'Spring', 2010),
(45565, 'CS-319', 1, 'Spring', 2010),
(45565, 'CS-315', 1, 'Spring', 2010),
(83821, 'CS-347', 1, 'Fall', 2009),
(83821, 'CS-347', 1, 'Spring', 2010),
(12121, 'FIN-201', 1, 'Spring', 2010),
(32343, 'HIS-351', 1, 'Spring', 2010),
(15151, 'MU-199', 1, 'Spring', 2010),
(76766, 'BIO-101', 1, 'Summer', 2009),
(76766, 'BIO-301', 1, 'Summer', 2010),
(98345, 'EE-181', 1, 'Spring', 2010),
(22222, 'PHY-101', 1, 'Fall', 2009); 