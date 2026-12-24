-- ==========================================
-- Vikram Portfolio - Seed Data (PostgreSQL)
-- ==========================================
-- NOTE: This file is NOT executed automatically (spring.sql.init.mode=never).
-- To seed your database for the first time, you can either:
--   1. Set DATABASE_URL and run: spring.sql.init.mode=always (once), then set back to 'never'
--   2. Execute this file directly against your Voroa PostgreSQL database using psql or a DB client
--
-- These INSERT statements use standard SQL and are safe to re-run because
-- Hibernate's ddl-auto=update creates tables with auto-increment IDs,
-- and duplicate inserts will simply create new rows with new IDs.
-- If you want true idempotency, add unique constraints and use ON CONFLICT DO NOTHING.

-- Profile
INSERT INTO profile (name, title, bio, image_url, email, phone, github, linkedin, resume_url) VALUES (
    'Vikram S',
    'Cloud Computing Enthusiast',
    'Hi, I''m Vikram! 👋 I''m passionate about cloud computing and building reliable, scalable infrastructure solutions. I have hands-on experience with AWS services, including EC2, S3, IAM, and VPC, along with Linux fundamentals. I enjoy exploring cloud technologies, deploying applications, understanding infrastructure, and solving real-world technical challenges. I''m continuously developing my skills in cloud computing and infrastructure management.',
    '',
    'vikramsaravanan12345@gmail.com',
    '+91 8754062289',
    'https://github.com/vikram5425',
    'https://www.linkedin.com/in/vikram-s-saravanan',
    'https://drive.google.com/file/d/1S00uyu5FM_OJJs9fdMMw68AGpxlVz6yQ/view?usp=drive_link'
);

-- About
INSERT INTO about (subtitle, heading, first_paragraph, second_paragraph, name, email, location, availability_status) VALUES (
    'Cloud Computing & Engineering',
    'About Me',
    'I''m a B.Sc Computer Science student at Dr. SNS Rajalakshmi Arts and Science College focused on Cloud Computing and Cloud Engineering. I am building hands-on experience with AWS, Linux fundamentals, networking concepts, cloud infrastructure, cloud deployment, and automation to support reliable and scalable systems. Alongside my primary focus on cloud engineering, I also have foundational experience in Java Full Stack Development gained through my internship and academic projects.',
    'My goal is to launch my career as a Cloud Engineer where I can contribute to cloud infrastructure, deployment workflows, and practical problem-solving while continuing to strengthen my engineering skills. I enjoy learning modern cloud technologies, understanding how systems operate end to end, and growing through real-world challenges.',
    'Vikram S',
    'vikramsaravanan12345@gmail.com',
    'Tamil Nadu, India',
    'Open to Work'
);

-- Projects
INSERT INTO projects (title, description, tech_stack, features, image_url, live_url, github_url) VALUES (
    'Student Management System',
    'A comprehensive system for managing student records with full CRUD functionality and MySQL database integration.',
    'Java, Spring Boot, MySQL, HTML, CSS, JavaScript',
    'Add Students|Update Students|Delete Students|Search Students|MySQL Database Integration',
    '',
    '#',
    'https://github.com/vikram/student-management-system'
);

INSERT INTO projects (title, description, tech_stack, features, image_url, live_url, github_url) VALUES (
    'Student Grade Management System',
    'An application for managing student grades with automated GPA calculation and performance analysis.',
    'Java, JDBC, MySQL',
    'Grade Calculation|GPA Calculation|Performance Analysis|Result Generation',
    '',
    '#',
    'https://github.com/vikram/grade-management-system'
);

-- Skills - Cloud & Infrastructure
INSERT INTO skills (name, category, proficiency, icon) VALUES ('AWS EC2', 'Cloud & Infrastructure', 75, '🖥️');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('AWS S3', 'Cloud & Infrastructure', 78, '🪣');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('AWS IAM', 'Cloud & Infrastructure', 72, '🔐');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('AWS VPC', 'Cloud & Infrastructure', 70, '🌐');

-- Skills - Backend
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Java', 'Backend', 92, '☕');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Spring Boot', 'Backend', 85, '🍃');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Hibernate', 'Backend', 80, '🔄');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('JPA', 'Backend', 80, '📦');

-- Skills - Database
INSERT INTO skills (name, category, proficiency, icon) VALUES ('MySQL', 'Database', 88, '🗄️');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('SQL', 'Database', 90, '📊');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('PostgreSQL', 'Database', 75, '🐘');

-- Skills - Operating Systems & Networking
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Linux', 'Operating Systems & Networking', 75, '🐧');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Computer Networking', 'Operating Systems & Networking', 72, '🔌');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Apache', 'Operating Systems & Networking', 65, '🪶');

-- Skills - Frontend
INSERT INTO skills (name, category, proficiency, icon) VALUES ('HTML', 'Frontend', 90, '🌐');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('CSS', 'Frontend', 70, '🎨');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('JavaScript', 'Frontend', 50, '⚡');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Bootstrap', 'Frontend', 45, '📱');

-- Skills - Tools & Technologies
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Git', 'Tools & Technologies', 85, '🔀');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('GitHub', 'Tools & Technologies', 88, '🐙');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('Maven', 'Tools & Technologies', 75, '📦');
INSERT INTO skills (name, category, proficiency, icon) VALUES ('VS Code', 'Tools & Technologies', 90, '💻');

-- Experience
INSERT INTO experiences (title, company, duration, responsibilities, type, certificate_url) VALUES (
    'Java Full Stack Intern',
    'Edu Tantr (VDT Edu Tantr Ventures Pvt. Ltd.), Bengaluru',
    'Jan – Mar 2026 (3 Months)',
    'Completed an intensive offline Java Full Stack program covering Spring Boot, REST API development, and frontend basics in a professional environment; organisation is AICTE-recognised and ISO 21001:2018 certified.|Gained hands-on exposure to full-stack project workflows, Git-based version control, and collaborative development.',
    'Internship',
    'https://drive.google.com/file/d/1ZjV3xuulbBecSRZKY5PAoqWQWV1qcUMR/view?usp=drivesdk'
);
INSERT INTO experiences (title, company, duration, responsibilities, type, certificate_url) VALUES (
    'Java Development Intern',
    'Cognifyz Technologies',
    'Jan – Feb 2026',
    'Completed Java Development Internship tasks focused on core Java programming and problem-solving.',
    'Internship',
    'https://drive.google.com/file/d/1BRFWxfuLTAVOrpG4BSiDb_Mky9PVdLuc/view?usp=drivesdk'
);
INSERT INTO experiences (title, company, duration, responsibilities, type, certificate_url) VALUES (
    'Java Intern',
    'V Net Technologies',
    'May – Jun 2026',
    'Completed Java Internship training covering Java application development fundamentals.',
    'Internship',
    'https://drive.google.com/file/d/1shpW95nSQiskmktOHQZyMVmazVF-QnK1/view?usp=drivesdk'
);
INSERT INTO experiences (title, company, duration, responsibilities, type, certificate_url) VALUES (
    'Java Full Stack Field Project',
    'Sun Software Solutions',
    '2025 · Grade A',
    'Completed Java Full Stack Field Project training and earned Grade A.',
    'Field Project',
    'https://drive.google.com/file/d/12r0AfMPuvUyi_p71ToeEqPdoF_xFXcv-/view?usp=drivesdk'
);

-- Certificates: Cloud & AI
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('AWS Cloud Practitioner Essentials', 'AWS Training & Certification', 'Feb 2026', 'https://drive.google.com/file/d/1p8soLCT-T5ER2rL8BMoQEueKw_j_0iQB/view?usp=drivesdk', '', 'Cloud & AI', '');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Oracle Cloud Infrastructure 2025 Certified Foundations Associate', 'Oracle', 'Oct 2025', 'https://drive.google.com/file/d/14sijLWekmWKRvivcUudwVu46MXbfcx5-/view?usp=drivesdk', '', 'Cloud & AI', '102415081OCI25FNDCFA');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Oracle Cloud Infrastructure 2025 Certified Data Science Professional', 'Oracle', 'Oct 2025', 'https://drive.google.com/file/d/1bZG8XCdRuQjekCQuNA-xmcGnpF3Z5Ow_/view?usp=drivesdk', '', 'Cloud & AI', '102415081OCI25DSOCP');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Oracle Cloud Infrastructure 2025 Certified AI Foundations Associate', 'Oracle', 'Oct 2025', 'https://drive.google.com/file/d/1xe0UDIKcaXnWwuma4saB_srRqEH7JNsl/view?usp=drivesdk', '', 'Cloud & AI', '102415081OCI25AICFA');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Databricks Accredited AI Agent Fundamentals', 'Databricks Academy', 'Dec 2025', 'https://drive.google.com/file/d/1DesEIIGg5cKSCnN01tnaRtsx3zfGvk0s/view?usp=drivesdk', '', 'Cloud & AI', '');

-- Certificates: Backend, Databases & Core Tech
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Monitoring MongoDB with Built-in Tools', 'MongoDB', 'Apr 2026', 'https://www.credly.com/badges/96a8460d-5cf1-499e-90fe-89fb6e4e28d5', '', 'Backend, Databases & Core Tech', '');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Java (Basic) Skill Certification', 'HackerRank', 'Mar 2026', 'https://drive.google.com/file/d/12lFDJ1nYYNYr4W4cgcpNtO74n_dOIaVJ/view?usp=drivesdk', '', 'Backend, Databases & Core Tech', '4F9FEB7437DD');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Java Certification Course', 'Intellipaat Academy', 'Jun 2026', 'https://drive.google.com/file/d/13kyxvQQvngXtEeEHWTbiqe32C7LtROJj/view?usp=drivesdk', '', 'Backend, Databases & Core Tech', '31679-927-298450');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Introduction to Transact-SQL', 'Microsoft Learn', 'Dec 2025', 'https://drive.google.com/file/d/1cORJ_keHJFhdVWWMPm0qS-YjvM01Nug-/view?usp=drivesdk', '', 'Backend, Databases & Core Tech', '');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Introduction to Data Science', 'Cisco Networking Academy', 'Feb 2026', 'https://drive.google.com/file/d/198WSypXlW9Eyaqvs41-ijwLH6fyLx0Tf/view?usp=drivesdk', '', 'Backend, Databases & Core Tech', '');
INSERT INTO certificates (title, issuer, date, credential_url, image_url, category, credential_id) VALUES ('Software Engineering Job Simulation', 'Accenture / Forage', 'May 2025', 'https://drive.google.com/file/d/1mztG1QzwrJRu4SCApHJqrL_OOTdKIxGL/view?usp=drivesdk', '', 'Backend, Databases & Core Tech', '');

-- Education
INSERT INTO education (degree, institution, cgpa, graduation_year, description) VALUES (
    'B.Sc Computer Science',
    'Dr. SNS Rajalakshmi Arts and Science College',
    '8.4/10',
    '2027 (Expected)',
    'Pursuing Bachelor of Science in Computer Science with focus on Java Full Stack Development and Database Management.'
);
